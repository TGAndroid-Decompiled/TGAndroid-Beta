package defpackage;
public abstract class ftd {
    public static final int a = 0;

    static {
        int i = ktd.D;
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
            int i = drd.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            drd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static kre b(int i, int i2, ri0 ri0Var, String str, jue jueVar) {
        try {
            rse s = kte.s();
            int i3 = ri0Var.a;
            s.b();
            kte.r((kte) s.b, i3);
            String str2 = ri0Var.c;
            s.b();
            kte.o((kte) s.b, str2);
            int i4 = ri0Var.b;
            if (i4 != 0) {
                s.b();
                kte.p((kte) s.b, i4);
            }
            if (i != 0) {
                s.b();
                kte.q((kte) s.b, i);
            }
            if (str != null) {
                s.b();
                kte.n((kte) s.b, str);
            }
            yqe u = kre.u();
            u.c(s);
            u.b();
            kre.t((kre) u.b, i2);
            if (!jueVar.equals(jue.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                kre.p((kre) u.b, jueVar);
            }
            return (kre) u.a();
        } catch (Throwable th) {
            drd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static kse c(int i, jue jueVar) {
        try {
            sre s = kse.s();
            s.b();
            kse.r((kse) s.b, i);
            if (!jueVar.equals(jue.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                kse.o((kse) s.b, jueVar);
            }
            return (kse) s.a();
        } catch (Exception e) {
            drd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
