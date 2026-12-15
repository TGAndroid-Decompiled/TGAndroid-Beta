package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class q16 {
    public static final v36[] d;
    public final String a;
    public final ThreadLocal b;
    public final us8 c;

    static {
        q59 q59Var = new q59(gb1.NO_RECEIVER, q16.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        uh9.a.getClass();
        d = new v36[]{q59Var};
    }

    public q16(Context context, String str) {
        us8 us8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        nx8 nx8Var = new nx8(new vv4(this) {
            public final q16 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                q16 q16Var = this.b;
                switch (b) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        String b2 = uh9.a(q16.class).b();
                        Log.w(b2, "CorruptionException in " + q16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new gq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = q16Var.a;
                        LinkedHashSet linkedHashSet = dta.a;
                        linkedHashSet.getClass();
                        return fo2.a(new bta(context2, str2, eta.a, new ra3(linkedHashSet, null, (byte) 3), new fqb(3, null)));
                }
            }
        }, (byte) 7);
        vv4 vv4Var = new vv4(this) {
            public final q16 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                q16 q16Var = this.b;
                switch (b) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        String b2 = uh9.a(q16.class).b();
                        Log.w(b2, "CorruptionException in " + q16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new gq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = q16Var.a;
                        LinkedHashSet linkedHashSet = dta.a;
                        linkedHashSet.getClass();
                        return fo2.a(new bta(context2, str2, eta.a, new ra3(linkedHashSet, null, (byte) 3), new fqb(3, null)));
                }
            }
        };
        mf3 mf3Var = bs3.a;
        me3 me3Var = me3.c;
        w16 w16Var = new w16();
        me3Var.getClass();
        oz2 a = zpe.a(bpe.c(me3Var, w16Var));
        b96 b96Var = new b96(str, nx8Var, vv4Var, a);
        d[0].getClass();
        us8 us8Var2 = (us8) b96Var.c;
        if (us8Var2 == null) {
            synchronized (b96Var.b) {
                if (((us8) b96Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    vs8 vs8Var = new vs8((byte) 0, applicationContext, b96Var);
                    b96Var.c = new us8(new us8(new jb3(new ch4(ytf.d, ah4.c, new bh4(vs8Var, (byte) 2)), fo2.a(new uj1((List) vv4Var.invoke(applicationContext), null, (byte) 3)), nx8Var, a)));
                }
                us8Var = (us8) b96Var.c;
                us8Var.getClass();
            }
            us8Var2 = us8Var;
        }
        this.c = us8Var2;
    }

    public final void a(vv4 vv4Var) {
        gq7 gq7Var = (gq7) r5e.a(new uj1(this, vv4Var, null, (byte) 6));
    }

    public final Object b(ws8 ws8Var, Long l) {
        ws8Var.getClass();
        return r5e.a(new o16(this, ws8Var, l, null, (byte) 0));
    }
}
