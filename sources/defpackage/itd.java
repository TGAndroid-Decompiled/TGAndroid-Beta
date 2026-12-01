package defpackage;
public abstract class itd {
    public static final int a = 0;

    static {
        int i = ntd.D;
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
            int i = grd.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            grd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static nre b(int i, int i2, ri0 ri0Var, String str, mue mueVar) {
        try {
            use s = nte.s();
            int i3 = ri0Var.a;
            s.b();
            nte.r((nte) s.b, i3);
            String str2 = ri0Var.c;
            s.b();
            nte.o((nte) s.b, str2);
            int i4 = ri0Var.b;
            if (i4 != 0) {
                s.b();
                nte.p((nte) s.b, i4);
            }
            if (i != 0) {
                s.b();
                nte.q((nte) s.b, i);
            }
            if (str != null) {
                s.b();
                nte.n((nte) s.b, str);
            }
            bre u = nre.u();
            u.c(s);
            u.b();
            nre.t((nre) u.b, i2);
            if (!mueVar.equals(mue.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                nre.p((nre) u.b, mueVar);
            }
            return (nre) u.a();
        } catch (Throwable th) {
            grd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static nse c(int i, mue mueVar) {
        try {
            vre s = nse.s();
            s.b();
            nse.r((nse) s.b, i);
            if (!mueVar.equals(mue.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                nse.o((nse) s.b, mueVar);
            }
            return (nse) s.a();
        } catch (Exception e) {
            grd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
