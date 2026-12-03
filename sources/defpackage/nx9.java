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
public final class nx9 implements Closeable {
    public static final r54 f = new r54("proto");
    public final rz9 a;
    public final fl2 b;
    public final fl2 c;
    public final qa0 d;
    public final e29 e;

    public nx9(fl2 fl2Var, fl2 fl2Var2, qa0 qa0Var, rz9 rz9Var, e29 e29Var) {
        this.a = rz9Var;
        this.b = fl2Var;
        this.c = fl2Var2;
        this.d = qa0Var;
        this.e = e29Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, rb0 rb0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(rb0Var.a, String.valueOf(xr8.a(rb0Var.c))));
        byte[] bArr = rb0Var.b;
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
            sb.append(((eb0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, lx9 lx9Var) {
        try {
            return lx9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        rz9 rz9Var = this.a;
        Objects.requireNonNull(rz9Var);
        fl2 fl2Var = this.c;
        long e = fl2Var.e();
        while (true) {
            try {
                return rz9Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (fl2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e2);
                }
            }
        }
    }

    public final Object c(lx9 lx9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = lx9Var.apply(a);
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

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, rb0 rb0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, rb0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new o98(this, arrayList, rb0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, ei6 ei6Var, String str) {
        c(new ot0(str, ei6Var, j, (byte) 8));
    }

    public final Object f(omb ombVar) {
        SQLiteDatabase a = a();
        fl2 fl2Var = this.c;
        long e = fl2Var.e();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object m = ombVar.m();
                    a.setTransactionSuccessful();
                    return m;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (fl2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e2);
                }
            }
        }
    }
}
