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
    public final ko8 c;

    static {
        x09 x09Var = new x09(ga1.NO_RECEIVER, cy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        id9.a.getClass();
        d = new h06[]{x09Var};
    }

    public cy5(Context context, String str) {
        ko8 ko8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        xb9 xb9Var = new xb9(new st4(this) {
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
                        String b2 = id9.a(cy5.class).b();
                        Log.w(b2, "CorruptionException in " + cy5Var.a + " DataStore running in process " + Process.myPid(), dz2Var);
                        return new cn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = cy5Var.a;
                        LinkedHashSet linkedHashSet = moa.a;
                        linkedHashSet.getClass();
                        return wm2.a(new koa(context2, str2, noa.a, new c93(linkedHashSet, null, (byte) 3), new xkb(3, null)));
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
                        String b2 = id9.a(cy5.class).b();
                        Log.w(b2, "CorruptionException in " + cy5Var.a + " DataStore running in process " + Process.myPid(), dz2Var);
                        return new cn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = cy5Var.a;
                        LinkedHashSet linkedHashSet = moa.a;
                        linkedHashSet.getClass();
                        return wm2.a(new koa(context2, str2, noa.a, new c93(linkedHashSet, null, (byte) 3), new xkb(3, null)));
                }
            }
        };
        wd3 wd3Var = hq3.a;
        wc3 wc3Var = wc3.c;
        iy5 iy5Var = new iy5();
        wc3Var.getClass();
        by2 a = fke.a(hje.c(wc3Var, iy5Var));
        l56 l56Var = new l56(str, xb9Var, st4Var, a);
        d[0].getClass();
        ko8 ko8Var2 = (ko8) l56Var.c;
        if (ko8Var2 == null) {
            synchronized (l56Var.b) {
                if (((ko8) l56Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    lo8 lo8Var = new lo8((byte) 0, applicationContext, l56Var);
                    l56Var.c = new ko8(new ko8(new u93(new ye4(iof.d, we4.c, new xe4(lo8Var, (byte) 2)), wm2.a(new wi1((List) st4Var.invoke(applicationContext), null, (byte) 3)), xb9Var, a)));
                }
                ko8Var = (ko8) l56Var.c;
                ko8Var.getClass();
            }
            ko8Var2 = ko8Var;
        }
        this.c = ko8Var2;
    }

    public final void a(st4 st4Var) {
        cn7 cn7Var = (cn7) b0e.a(new wi1(this, st4Var, null, (byte) 6));
    }

    public final Object b(mo8 mo8Var, Long l) {
        mo8Var.getClass();
        return b0e.a(new ay5(this, mo8Var, l, null, (byte) 0));
    }
}
