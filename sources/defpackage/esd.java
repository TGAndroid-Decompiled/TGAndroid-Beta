package defpackage;
public abstract class esd {
    public static final int a = 0;

    static {
        int i = jsd.D;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i = dqd.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static lqe b(int i, int i2, gi0 gi0Var, String str, kte kteVar) {
        try {
            sre s = lse.s();
            int i3 = gi0Var.a;
            s.b();
            lse.r((lse) s.b, i3);
            String str2 = gi0Var.c;
            s.b();
            lse.o((lse) s.b, str2);
            int i4 = gi0Var.b;
            if (i4 != 0) {
                s.b();
                lse.p((lse) s.b, i4);
            }
            if (i != 0) {
                s.b();
                lse.q((lse) s.b, i);
            }
            if (str != null) {
                s.b();
                lse.n((lse) s.b, str);
            }
            zpe u = lqe.u();
            u.c(s);
            u.b();
            lqe.t((lqe) u.b, i2);
            if (!kteVar.equals(kte.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                lqe.p((lqe) u.b, kteVar);
            }
            return (lqe) u.a();
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static lre c(int i, kte kteVar) {
        try {
            tqe s = lre.s();
            s.b();
            lre.r((lre) s.b, i);
            if (!kteVar.equals(kte.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                lre.o((lre) s.b, kteVar);
            }
            return (lre) s.a();
        } catch (Exception e) {
            dqd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
