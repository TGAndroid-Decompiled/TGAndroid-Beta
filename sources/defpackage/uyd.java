package defpackage;
public abstract class uyd {
    public static final int a = 0;

    static {
        int i = zyd.D;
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
            int i = swd.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static zwe b(int i, int i2, qj0 qj0Var, String str, xze xzeVar) {
        try {
            gye s = zye.s();
            int i3 = qj0Var.a;
            s.b();
            zye.r((zye) s.b, i3);
            String str2 = qj0Var.c;
            s.b();
            zye.o((zye) s.b, str2);
            int i4 = qj0Var.b;
            if (i4 != 0) {
                s.b();
                zye.p((zye) s.b, i4);
            }
            if (i != 0) {
                s.b();
                zye.q((zye) s.b, i);
            }
            if (str != null) {
                s.b();
                zye.n((zye) s.b, str);
            }
            nwe u = zwe.u();
            u.c(s);
            u.b();
            zwe.t((zwe) u.b, i2);
            if (!xzeVar.equals(xze.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                zwe.p((zwe) u.b, xzeVar);
            }
            return (zwe) u.a();
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static zxe c(int i, xze xzeVar) {
        try {
            hxe s = zxe.s();
            s.b();
            zxe.r((zxe) s.b, i);
            if (!xzeVar.equals(xze.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                zxe.o((zxe) s.b, xzeVar);
            }
            return (zxe) s.a();
        } catch (Exception e) {
            swd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
