package defpackage;
public abstract class gyd {
    public static final int a = 0;

    static {
        int i = lyd.D;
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
            int i = ewd.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static lwe b(int i, int i2, qj0 qj0Var, String str, jze jzeVar) {
        try {
            sxe s = lye.s();
            int i3 = qj0Var.a;
            s.b();
            lye.r((lye) s.b, i3);
            String str2 = qj0Var.c;
            s.b();
            lye.o((lye) s.b, str2);
            int i4 = qj0Var.b;
            if (i4 != 0) {
                s.b();
                lye.p((lye) s.b, i4);
            }
            if (i != 0) {
                s.b();
                lye.q((lye) s.b, i);
            }
            if (str != null) {
                s.b();
                lye.n((lye) s.b, str);
            }
            zve u = lwe.u();
            u.c(s);
            u.b();
            lwe.t((lwe) u.b, i2);
            if (!jzeVar.equals(jze.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                lwe.p((lwe) u.b, jzeVar);
            }
            return (lwe) u.a();
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static lxe c(int i, jze jzeVar) {
        try {
            twe s = lxe.s();
            s.b();
            lxe.r((lxe) s.b, i);
            if (!jzeVar.equals(jze.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                lxe.o((lxe) s.b, jzeVar);
            }
            return (lxe) s.a();
        } catch (Exception e) {
            ewd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
