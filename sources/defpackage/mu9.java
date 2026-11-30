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
public final class mu9 implements Closeable {
    public static final w34 f = new w34("proto");
    public final qw9 a;
    public final xj2 b;
    public final xj2 c;
    public final s90 d;
    public final az8 e;

    public mu9(xj2 xj2Var, xj2 xj2Var2, s90 s90Var, qw9 qw9Var, az8 az8Var) {
        this.a = qw9Var;
        this.b = xj2Var;
        this.c = xj2Var2;
        this.d = s90Var;
        this.e = az8Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, ta0 ta0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(ta0Var.a, String.valueOf(vo8.a(ta0Var.c))));
        byte[] bArr = ta0Var.b;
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
            sb.append(((ga0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, ku9 ku9Var) {
        try {
            return ku9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        qw9 qw9Var = this.a;
        Objects.requireNonNull(qw9Var);
        xj2 xj2Var = this.c;
        long e = xj2Var.e();
        while (true) {
            try {
                return qw9Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (xj2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e2);
                }
            }
        }
    }

    public final Object c(ku9 ku9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = ku9Var.apply(a);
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

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, ta0 ta0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, ta0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new n68(this, arrayList, ta0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, gf6 gf6Var, String str) {
        c(new ps0(str, gf6Var, j, (byte) 8));
    }

    public final Object f(ijb ijbVar) {
        SQLiteDatabase a = a();
        xj2 xj2Var = this.c;
        long e = xj2Var.e();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object j = ijbVar.j();
                    a.setTransactionSuccessful();
                    return j;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (xj2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e2);
                }
            }
        }
    }
}
