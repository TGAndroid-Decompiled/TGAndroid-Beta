package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class v66 {
    public static final z86[] d;
    public final String a;
    public final ThreadLocal b;
    public final lz8 c;

    static {
        ic9 ic9Var = new ic9(xb1.NO_RECEIVER, v66.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        po9.a.getClass();
        d = new z86[]{ic9Var};
    }

    public v66(Context context, String str) {
        lz8 lz8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        kf8 kf8Var = new kf8(new xz4(this) {
            public final v66 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                v66 v66Var = this.b;
                switch (b) {
                    case 0:
                        v13 v13Var = (v13) obj;
                        v13Var.getClass();
                        String b2 = po9.a(v66.class).b();
                        Log.w(b2, "CorruptionException in " + v66Var.a + " DataStore running in process " + Process.myPid(), v13Var);
                        return new fw7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = v66Var.a;
                        LinkedHashSet linkedHashSet = w0b.a;
                        linkedHashSet.getClass();
                        return ip2.a(new u0b(context2, str2, x0b.a, new xb3(linkedHashSet, null, (byte) 3), new gyb(3, null)));
                }
            }
        }, (byte) 14);
        xz4 xz4Var = new xz4(this) {
            public final v66 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                v66 v66Var = this.b;
                switch (b) {
                    case 0:
                        v13 v13Var = (v13) obj;
                        v13Var.getClass();
                        String b2 = po9.a(v66.class).b();
                        Log.w(b2, "CorruptionException in " + v66Var.a + " DataStore running in process " + Process.myPid(), v13Var);
                        return new fw7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = v66Var.a;
                        LinkedHashSet linkedHashSet = w0b.a;
                        linkedHashSet.getClass();
                        return ip2.a(new u0b(context2, str2, x0b.a, new xb3(linkedHashSet, null, (byte) 3), new gyb(3, null)));
                }
            }
        };
        ih3 ih3Var = qu3.a;
        gg3 gg3Var = gg3.c;
        b76 b76Var = new b76();
        gg3Var.getClass();
        t03 a = h1f.a(f0f.c(gg3Var, b76Var));
        fe6 fe6Var = new fe6(str, kf8Var, xz4Var, a);
        d[0].getClass();
        lz8 lz8Var2 = (lz8) fe6Var.c;
        if (lz8Var2 == null) {
            synchronized (fe6Var.b) {
                if (((lz8) fe6Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    mz8 mz8Var = new mz8((byte) 0, applicationContext, fe6Var);
                    fe6Var.c = new lz8(new lz8(new pc3(new rk4(c5g.d, pk4.c, new qk4(mz8Var, (byte) 2)), ip2.a(new ok1((List) xz4Var.invoke(applicationContext), null, (byte) 3)), kf8Var, a)));
                }
                lz8Var = (lz8) fe6Var.c;
                lz8Var.getClass();
            }
            lz8Var2 = lz8Var;
        }
        this.c = lz8Var2;
    }

    public final void a(xz4 xz4Var) {
        fw7 fw7Var = (fw7) ige.a(new ok1(this, xz4Var, null, (byte) 6));
    }

    public final Object b(nz8 nz8Var, Long l) {
        nz8Var.getClass();
        return ige.a(new t66(this, nz8Var, l, null, (byte) 0));
    }
}
