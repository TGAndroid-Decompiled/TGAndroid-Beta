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
public final class a0a implements Closeable {
    public static final z54 f = new z54("proto");
    public final e2a a;
    public final nl2 b;
    public final nl2 c;
    public final ab0 d;
    public final f59 e;

    public a0a(nl2 nl2Var, nl2 nl2Var2, ab0 ab0Var, e2a e2aVar, f59 f59Var) {
        this.a = e2aVar;
        this.b = nl2Var;
        this.c = nl2Var2;
        this.d = ab0Var;
        this.e = f59Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, bc0 bc0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(bc0Var.a, String.valueOf(tu8.a(bc0Var.c))));
        byte[] bArr = bc0Var.b;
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

    public static String g(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((ob0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, yz9 yz9Var) {
        try {
            return yz9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        e2a e2aVar = this.a;
        Objects.requireNonNull(e2aVar);
        nl2 nl2Var = this.c;
        long d = nl2Var.d();
        while (true) {
            try {
                return e2aVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (nl2Var.d() < this.d.c + d) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    public final Object c(yz9 yz9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = yz9Var.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    @Override
    public final void close() {
        this.a.close();
    }

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, bc0 bc0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, bc0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new ic8(this, arrayList, bc0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, yj6 yj6Var, String str) {
        c(new yt0(str, yj6Var, j, (byte) 8));
    }

    public final Object f(fpb fpbVar) {
        SQLiteDatabase a = a();
        nl2 nl2Var = this.c;
        long d = nl2Var.d();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object l = fpbVar.l();
                    a.setTransactionSuccessful();
                    return l;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (nl2Var.d() < this.d.c + d) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
