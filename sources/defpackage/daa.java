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
public final class daa implements Closeable {
    public static final ra4 f = new ra4("proto");
    public final lca a;
    public final fo2 b;
    public final fo2 c;
    public final mc0 d;
    public final me9 e;

    public daa(fo2 fo2Var, fo2 fo2Var2, mc0 mc0Var, lca lcaVar, me9 me9Var) {
        this.a = lcaVar;
        this.b = fo2Var;
        this.c = fo2Var2;
        this.d = mc0Var;
        this.e = me9Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, nd0 nd0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(nd0Var.a, String.valueOf(w39.a(nd0Var.c))));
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

    public static Object l(Cursor cursor, baa baaVar) {
        try {
            return baaVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        lca lcaVar = this.a;
        Objects.requireNonNull(lcaVar);
        fo2 fo2Var = this.c;
        long u = fo2Var.u();
        while (true) {
            try {
                return lcaVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (fo2Var.u() < this.d.c + u) {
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

    public final Object d(baa baaVar) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = baaVar.apply(a);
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
        l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new kl8(this, arrayList, nd0Var, (byte) 9));
        return arrayList;
    }

    public final void f(long j, mr6 mr6Var, String str) {
        d(new mv0(str, mr6Var, j, (byte) 8));
    }

    public final Object i(c1c c1cVar) {
        SQLiteDatabase a = a();
        fo2 fo2Var = this.c;
        long u = fo2Var.u();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object n = c1cVar.n();
                    a.setTransactionSuccessful();
                    return n;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (fo2Var.u() < this.d.c + u) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
