package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class l16 {
    public static final q36[] d;
    public final String a;
    public final ThreadLocal b;
    public final os8 c;

    static {
        k59 k59Var = new k59(gb1.NO_RECEIVER, l16.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        oh9.a.getClass();
        d = new q36[]{k59Var};
    }

    public l16(Context context, String str) {
        os8 os8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        hx8 hx8Var = new hx8(new qv4(this) {
            public final l16 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                l16 l16Var = this.b;
                switch (b) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        String b2 = oh9.a(l16.class).b();
                        Log.w(b2, "CorruptionException in " + l16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new aq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = l16Var.a;
                        LinkedHashSet linkedHashSet = xsa.a;
                        linkedHashSet.getClass();
                        return fo2.a(new vsa(context2, str2, ysa.a, new ra3(linkedHashSet, null, (byte) 3), new spb(3, null)));
                }
            }
        }, (byte) 7);
        qv4 qv4Var = new qv4(this) {
            public final l16 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                l16 l16Var = this.b;
                switch (b) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        String b2 = oh9.a(l16.class).b();
                        Log.w(b2, "CorruptionException in " + l16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new aq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = l16Var.a;
                        LinkedHashSet linkedHashSet = xsa.a;
                        linkedHashSet.getClass();
                        return fo2.a(new vsa(context2, str2, ysa.a, new ra3(linkedHashSet, null, (byte) 3), new spb(3, null)));
                }
            }
        };
        mf3 mf3Var = yr3.a;
        me3 me3Var = me3.c;
        r16 r16Var = new r16();
        me3Var.getClass();
        oz2 a = lpe.a(noe.c(me3Var, r16Var));
        w86 w86Var = new w86(str, hx8Var, qv4Var, a);
        d[0].getClass();
        os8 os8Var2 = (os8) w86Var.c;
        if (os8Var2 == null) {
            synchronized (w86Var.b) {
                if (((os8) w86Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    ps8 ps8Var = new ps8((byte) 0, applicationContext, w86Var);
                    w86Var.c = new os8(new os8(new jb3(new zg4(ktf.d, xg4.c, new yg4(ps8Var, (byte) 2)), fo2.a(new uj1((List) qv4Var.invoke(applicationContext), null, (byte) 3)), hx8Var, a)));
                }
                os8Var = (os8) w86Var.c;
                os8Var.getClass();
            }
            os8Var2 = os8Var;
        }
        this.c = os8Var2;
    }

    public final void a(qv4 qv4Var) {
        aq7 aq7Var = (aq7) d5e.a(new uj1(this, qv4Var, null, (byte) 6));
    }

    public final Object b(qs8 qs8Var, Long l) {
        qs8Var.getClass();
        return d5e.a(new j16(this, qs8Var, l, null, (byte) 0));
    }
}
