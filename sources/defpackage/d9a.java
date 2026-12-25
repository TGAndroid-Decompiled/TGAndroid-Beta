package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import j$.util.Objects;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class d9a implements Closeable {
    public static final pa4 f = new pa4("proto");
    public final lba a;
    public final do2 b;
    public final do2 c;
    public final mc0 d;
    public final nd9 e;

    public d9a(do2 do2Var, do2 do2Var2, mc0 mc0Var, lba lbaVar, nd9 nd9Var) {
        this.a = lbaVar;
        this.b = do2Var;
        this.c = do2Var2;
        this.d = mc0Var;
        this.e = nd9Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, nd0 nd0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(nd0Var.a, String.valueOf(w29.a(nd0Var.c))));
        byte[] bArr = nd0Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            if (!query.moveToNext()) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(query.getLong(0));
            }
            return valueOf;
        } finally {
            query.close();
        }
    }

    public static String j(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((ad0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object l(Cursor cursor, b9a b9aVar) {
        try {
            return b9aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        lba lbaVar = this.a;
        Objects.requireNonNull(lbaVar);
        do2 do2Var = this.c;
        long u = do2Var.u();
        while (true) {
            try {
                return lbaVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (do2Var.u() < this.d.c + u) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    @Override
    public final void close() {
        this.a.close();
    }

    public final Object d(b9a b9aVar) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = b9aVar.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, nd0 nd0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, nd0Var);
        if (b == null) {
            return arrayList;
        }
        l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new jk8(this, arrayList, nd0Var, (byte) 9));
        return arrayList;
    }

    public final void f(long j, jr6 jr6Var, String str) {
        d(new lv0(str, jr6Var, j, (byte) 8));
    }

    public final Object i(vzb vzbVar) {
        SQLiteDatabase a = a();
        do2 do2Var = this.c;
        long u = do2Var.u();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object n = vzbVar.n();
                    a.setTransactionSuccessful();
                    return n;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (do2Var.u() < this.d.c + u) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
