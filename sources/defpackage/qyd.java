package defpackage;
public abstract class qyd {
    public static final int a = 0;

    static {
        int i = vyd.D;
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
            int i = owd.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static vwe b(int i, int i2, qj0 qj0Var, String str, tze tzeVar) {
        try {
            cye s = vye.s();
            int i3 = qj0Var.a;
            s.b();
            vye.r((vye) s.b, i3);
            String str2 = qj0Var.c;
            s.b();
            vye.o((vye) s.b, str2);
            int i4 = qj0Var.b;
            if (i4 != 0) {
                s.b();
                vye.p((vye) s.b, i4);
            }
            if (i != 0) {
                s.b();
                vye.q((vye) s.b, i);
            }
            if (str != null) {
                s.b();
                vye.n((vye) s.b, str);
            }
            jwe u = vwe.u();
            u.c(s);
            u.b();
            vwe.t((vwe) u.b, i2);
            if (!tzeVar.equals(tze.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                vwe.p((vwe) u.b, tzeVar);
            }
            return (vwe) u.a();
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static vxe c(int i, tze tzeVar) {
        try {
            dxe s = vxe.s();
            s.b();
            vxe.r((vxe) s.b, i);
            if (!tzeVar.equals(tze.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                vxe.o((vxe) s.b, tzeVar);
            }
            return (vxe) s.a();
        } catch (Exception e) {
            owd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
