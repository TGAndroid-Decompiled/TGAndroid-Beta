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
public final class uv9 implements Closeable {
    public static final z34 f = new z34("proto");
    public final yx9 a;
    public final yj2 b;
    public final yj2 c;
    public final s90 d;
    public final j09 e;

    public uv9(yj2 yj2Var, yj2 yj2Var2, s90 s90Var, yx9 yx9Var, j09 j09Var) {
        this.a = yx9Var;
        this.b = yj2Var;
        this.c = yj2Var2;
        this.d = s90Var;
        this.e = j09Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, ta0 ta0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(ta0Var.a, String.valueOf(dq8.a(ta0Var.c))));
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

    public static Object h(Cursor cursor, sv9 sv9Var) {
        try {
            return sv9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        yx9 yx9Var = this.a;
        Objects.requireNonNull(yx9Var);
        yj2 yj2Var = this.c;
        long e = yj2Var.e();
        while (true) {
            try {
                return yx9Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (yj2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e2);
                }
            }
        }
    }

    public final Object c(sv9 sv9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = sv9Var.apply(a);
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
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new u78(this, arrayList, ta0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, lg6 lg6Var, String str) {
        c(new ps0(str, lg6Var, j, (byte) 8));
    }

    public final Object f(pkb pkbVar) {
        SQLiteDatabase a = a();
        yj2 yj2Var = this.c;
        long e = yj2Var.e();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object n = pkbVar.n();
                    a.setTransactionSuccessful();
                    return n;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (yj2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e2);
                }
            }
        }
    }
}
