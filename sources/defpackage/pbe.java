package defpackage;
public abstract class pbe {
    public static final int a = 0;

    static {
        int i = ube.G;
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
            int i = o9e.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static t9f b(int i, int i2, bl0 bl0Var, String str, rcf rcfVar) {
        try {
            abf s = tbf.s();
            int i3 = bl0Var.a;
            s.b();
            tbf.r((tbf) s.b, i3);
            String str2 = bl0Var.c;
            s.b();
            tbf.o((tbf) s.b, str2);
            int i4 = bl0Var.b;
            if (i4 != 0) {
                s.b();
                tbf.p((tbf) s.b, i4);
            }
            if (i != 0) {
                s.b();
                tbf.q((tbf) s.b, i);
            }
            if (str != null) {
                s.b();
                tbf.n((tbf) s.b, str);
            }
            h9f u = t9f.u();
            u.c(s);
            u.b();
            t9f.t((t9f) u.b, i2);
            if (!rcfVar.equals(rcf.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                t9f.p((t9f) u.b, rcfVar);
            }
            return (t9f) u.a();
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static taf c(int i, rcf rcfVar) {
        try {
            baf s = taf.s();
            s.b();
            taf.r((taf) s.b, i);
            if (!rcfVar.equals(rcf.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                taf.o((taf) s.b, rcfVar);
            }
            return (taf) s.a();
        } catch (Exception e) {
            o9e.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
