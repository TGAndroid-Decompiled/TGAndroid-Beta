package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class cy5 {
    public static final h06[] d;
    public final String a;
    public final ThreadLocal b;
    public final oo8 c;

    static {
        b19 b19Var = new b19(ga1.NO_RECEIVER, cy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        md9.a.getClass();
        d = new h06[]{b19Var};
    }

    public cy5(Context context, String str) {
        oo8 oo8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        bc9 bc9Var = new bc9(new st4(this) {
            public final cy5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                cy5 cy5Var = this.b;
                switch (b) {
                    case 0:
                        dz2 dz2Var = (dz2) obj;
                        dz2Var.getClass();
                        String b2 = md9.a(cy5.class).b();
                        Log.w(b2, "CorruptionException in " + cy5Var.a + " DataStore running in process " + Process.myPid(), dz2Var);
                        return new dn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = cy5Var.a;
                        LinkedHashSet linkedHashSet = qoa.a;
                        linkedHashSet.getClass();
                        return wm2.a(new ooa(context2, str2, roa.a, new c93(linkedHashSet, null, (byte) 3), new blb(3, null)));
                }
            }
        }, (byte) 2);
        st4 st4Var = new st4(this) {
            public final cy5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                cy5 cy5Var = this.b;
                switch (b) {
                    case 0:
                        dz2 dz2Var = (dz2) obj;
                        dz2Var.getClass();
                        String b2 = md9.a(cy5.class).b();
                        Log.w(b2, "CorruptionException in " + cy5Var.a + " DataStore running in process " + Process.myPid(), dz2Var);
                        return new dn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = cy5Var.a;
                        LinkedHashSet linkedHashSet = qoa.a;
                        linkedHashSet.getClass();
                        return wm2.a(new ooa(context2, str2, roa.a, new c93(linkedHashSet, null, (byte) 3), new blb(3, null)));
                }
            }
        };
        wd3 wd3Var = hq3.a;
        wc3 wc3Var = wc3.c;
        iy5 iy5Var = new iy5();
        wc3Var.getClass();
        by2 a = jke.a(lje.c(wc3Var, iy5Var));
        l56 l56Var = new l56(str, bc9Var, st4Var, a);
        d[0].getClass();
        oo8 oo8Var2 = (oo8) l56Var.c;
        if (oo8Var2 == null) {
            synchronized (l56Var.b) {
                if (((oo8) l56Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    po8 po8Var = new po8((byte) 0, applicationContext, l56Var);
                    l56Var.c = new oo8(new oo8(new u93(new ye4(mof.d, we4.c, new xe4(po8Var, (byte) 2)), wm2.a(new wi1((List) st4Var.invoke(applicationContext), null, (byte) 3)), bc9Var, a)));
                }
                oo8Var = (oo8) l56Var.c;
                oo8Var.getClass();
            }
            oo8Var2 = oo8Var;
        }
        this.c = oo8Var2;
    }

    public final void a(st4 st4Var) {
        dn7 dn7Var = (dn7) f0e.a(new wi1(this, st4Var, null, (byte) 6));
    }

    public final Object b(qo8 qo8Var, Long l) {
        qo8Var.getClass();
        return f0e.a(new ay5(this, qo8Var, l, null, (byte) 0));
    }
}
