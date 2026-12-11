package defpackage;
public abstract class owd {
    public static final int a = 0;

    static {
        int i = twd.D;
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
            int i = nud.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static sue b(int i, int i2, qj0 qj0Var, String str, qxe qxeVar) {
        try {
            zve s = swe.s();
            int i3 = qj0Var.a;
            s.b();
            swe.r((swe) s.b, i3);
            String str2 = qj0Var.c;
            s.b();
            swe.o((swe) s.b, str2);
            int i4 = qj0Var.b;
            if (i4 != 0) {
                s.b();
                swe.p((swe) s.b, i4);
            }
            if (i != 0) {
                s.b();
                swe.q((swe) s.b, i);
            }
            if (str != null) {
                s.b();
                swe.n((swe) s.b, str);
            }
            gue u = sue.u();
            u.c(s);
            u.b();
            sue.t((sue) u.b, i2);
            if (!qxeVar.equals(qxe.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                sue.p((sue) u.b, qxeVar);
            }
            return (sue) u.a();
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static sve c(int i, qxe qxeVar) {
        try {
            ave s = sve.s();
            s.b();
            sve.r((sve) s.b, i);
            if (!qxeVar.equals(qxe.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                sve.o((sve) s.b, qxeVar);
            }
            return (sve) s.a();
        } catch (Exception e) {
            nud.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
