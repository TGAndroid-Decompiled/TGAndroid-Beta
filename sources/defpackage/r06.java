package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class r06 {
    public static final w26[] d;
    public final String a;
    public final ThreadLocal b;
    public final yr8 c;

    static {
        t49 t49Var = new t49(db1.NO_RECEIVER, r06.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        vg9.a.getClass();
        d = new w26[]{t49Var};
    }

    public r06(Context context, String str) {
        yr8 yr8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        wl8 wl8Var = new wl8(new fv4(this) {
            public final r06 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                r06 r06Var = this.b;
                switch (b) {
                    case 0:
                        g03 g03Var = (g03) obj;
                        g03Var.getClass();
                        String b2 = vg9.a(r06.class).b();
                        Log.w(b2, "CorruptionException in " + r06Var.a + " DataStore running in process " + Process.myPid(), g03Var);
                        return new rp7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = r06Var.a;
                        LinkedHashSet linkedHashSet = vra.a;
                        linkedHashSet.getClass();
                        return tn2.a(new tra(context2, str2, wra.a, new fa3(linkedHashSet, null, (byte) 3), new lob(3, null)));
                }
            }
        }, (byte) 8);
        fv4 fv4Var = new fv4(this) {
            public final r06 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                r06 r06Var = this.b;
                switch (b) {
                    case 0:
                        g03 g03Var = (g03) obj;
                        g03Var.getClass();
                        String b2 = vg9.a(r06.class).b();
                        Log.w(b2, "CorruptionException in " + r06Var.a + " DataStore running in process " + Process.myPid(), g03Var);
                        return new rp7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = r06Var.a;
                        LinkedHashSet linkedHashSet = vra.a;
                        linkedHashSet.getClass();
                        return tn2.a(new tra(context2, str2, wra.a, new fa3(linkedHashSet, null, (byte) 3), new lob(3, null)));
                }
            }
        };
        af3 af3Var = lr3.a;
        ae3 ae3Var = ae3.c;
        x06 x06Var = new x06();
        ae3Var.getClass();
        ez2 a = vne.a(xme.c(ae3Var, x06Var));
        c86 c86Var = new c86(str, wl8Var, fv4Var, a);
        d[0].getClass();
        yr8 yr8Var2 = (yr8) c86Var.c;
        if (yr8Var2 == null) {
            synchronized (c86Var.b) {
                if (((yr8) c86Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    zr8 zr8Var = new zr8((byte) 0, applicationContext, c86Var);
                    c86Var.c = new yr8(new yr8(new xa3(new mg4(zrf.d, kg4.c, new lg4(zr8Var, (byte) 2)), tn2.a(new tj1((List) fv4Var.invoke(applicationContext), null, (byte) 3)), wl8Var, a)));
                }
                yr8Var = (yr8) c86Var.c;
                yr8Var.getClass();
            }
            yr8Var2 = yr8Var;
        }
        this.c = yr8Var2;
    }

    public final void a(fv4 fv4Var) {
        rp7 rp7Var = (rp7) s3e.a(new tj1(this, fv4Var, null, (byte) 6));
    }

    public final Object b(as8 as8Var, Long l) {
        as8Var.getClass();
        return s3e.a(new p06(this, as8Var, l, null, (byte) 0));
    }
}
