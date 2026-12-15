package defpackage;
public abstract class syd {
    public static final int a = 0;

    static {
        int i = xyd.D;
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
            int i = qwd.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static xwe b(int i, int i2, qj0 qj0Var, String str, vze vzeVar) {
        try {
            eye s = xye.s();
            int i3 = qj0Var.a;
            s.b();
            xye.r((xye) s.b, i3);
            String str2 = qj0Var.c;
            s.b();
            xye.o((xye) s.b, str2);
            int i4 = qj0Var.b;
            if (i4 != 0) {
                s.b();
                xye.p((xye) s.b, i4);
            }
            if (i != 0) {
                s.b();
                xye.q((xye) s.b, i);
            }
            if (str != null) {
                s.b();
                xye.n((xye) s.b, str);
            }
            lwe u = xwe.u();
            u.c(s);
            u.b();
            xwe.t((xwe) u.b, i2);
            if (!vzeVar.equals(vze.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                xwe.p((xwe) u.b, vzeVar);
            }
            return (xwe) u.a();
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static xxe c(int i, vze vzeVar) {
        try {
            fxe s = xxe.s();
            s.b();
            xxe.r((xxe) s.b, i);
            if (!vzeVar.equals(vze.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                xxe.o((xxe) s.b, vzeVar);
            }
            return (xxe) s.a();
        } catch (Exception e) {
            qwd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
