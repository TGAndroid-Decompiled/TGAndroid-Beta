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
public final class cw9 implements Closeable {
    public static final y44 f = new y44("proto");
    public final iy9 a;
    public final wj2 b;
    public final wj2 c;
    public final pb0 d;
    public final w19 e;

    public cw9(wj2 wj2Var, wj2 wj2Var2, pb0 pb0Var, iy9 iy9Var, w19 w19Var) {
        this.a = iy9Var;
        this.b = wj2Var;
        this.c = wj2Var2;
        this.d = pb0Var;
        this.e = w19Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, qc0 qc0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(qc0Var.a, String.valueOf(yr8.a(qc0Var.c))));
        byte[] bArr = qc0Var.b;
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
            sb.append(((dc0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object l(Cursor cursor, aw9 aw9Var) {
        try {
            return aw9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        iy9 iy9Var = this.a;
        Objects.requireNonNull(iy9Var);
        wj2 wj2Var = this.c;
        long a = wj2Var.a();
        while (true) {
            try {
                return iy9Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (wj2Var.a() < this.d.c + a) {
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

    public final Object d(aw9 aw9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = aw9Var.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, qc0 qc0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, qc0Var);
        if (b == null) {
            return arrayList;
        }
        l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new da8(this, arrayList, qc0Var, (byte) 9));
        return arrayList;
    }

    public final void f(long j, ci6 ci6Var, String str) {
        d(new wt0(str, ci6Var, j, (byte) 8));
    }

    public final Object i(ujb ujbVar) {
        SQLiteDatabase a = a();
        wj2 wj2Var = this.c;
        long a2 = wj2Var.a();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object l = ujbVar.l();
                    a.setTransactionSuccessful();
                    return l;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (wj2Var.a() < this.d.c + a2) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
