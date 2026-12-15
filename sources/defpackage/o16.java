package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class o16 {
    public static final t36[] d;
    public final String a;
    public final ThreadLocal b;
    public final ss8 c;

    static {
        o59 o59Var = new o59(gb1.NO_RECEIVER, o16.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        sh9.a.getClass();
        d = new t36[]{o59Var};
    }

    public o16(Context context, String str) {
        ss8 ss8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        lx8 lx8Var = new lx8(new tv4(this) {
            public final o16 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                o16 o16Var = this.b;
                switch (b) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        String b2 = sh9.a(o16.class).b();
                        Log.w(b2, "CorruptionException in " + o16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new eq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = o16Var.a;
                        LinkedHashSet linkedHashSet = bta.a;
                        linkedHashSet.getClass();
                        return fo2.a(new zsa(context2, str2, cta.a, new ra3(linkedHashSet, null, (byte) 3), new dqb(3, null)));
                }
            }
        }, (byte) 7);
        tv4 tv4Var = new tv4(this) {
            public final o16 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                o16 o16Var = this.b;
                switch (b) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        String b2 = sh9.a(o16.class).b();
                        Log.w(b2, "CorruptionException in " + o16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new eq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = o16Var.a;
                        LinkedHashSet linkedHashSet = bta.a;
                        linkedHashSet.getClass();
                        return fo2.a(new zsa(context2, str2, cta.a, new ra3(linkedHashSet, null, (byte) 3), new dqb(3, null)));
                }
            }
        };
        mf3 mf3Var = bs3.a;
        me3 me3Var = me3.c;
        u16 u16Var = new u16();
        me3Var.getClass();
        oz2 a = xpe.a(zoe.c(me3Var, u16Var));
        z86 z86Var = new z86(str, lx8Var, tv4Var, a);
        d[0].getClass();
        ss8 ss8Var2 = (ss8) z86Var.c;
        if (ss8Var2 == null) {
            synchronized (z86Var.b) {
                if (((ss8) z86Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    ts8 ts8Var = new ts8((byte) 0, applicationContext, z86Var);
                    z86Var.c = new ss8(new ss8(new jb3(new ch4(wtf.d, ah4.c, new bh4(ts8Var, (byte) 2)), fo2.a(new uj1((List) tv4Var.invoke(applicationContext), null, (byte) 3)), lx8Var, a)));
                }
                ss8Var = (ss8) z86Var.c;
                ss8Var.getClass();
            }
            ss8Var2 = ss8Var;
        }
        this.c = ss8Var2;
    }

    public final void a(tv4 tv4Var) {
        eq7 eq7Var = (eq7) p5e.a(new uj1(this, tv4Var, null, (byte) 6));
    }

    public final Object b(us8 us8Var, Long l) {
        us8Var.getClass();
        return p5e.a(new m16(this, us8Var, l, null, (byte) 0));
    }
}
