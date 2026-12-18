package defpackage;
public abstract class a9e {
    public static final int a = 0;

    static {
        int i = f9e.G;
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
            int i = z6e.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static g7f b(int i, int i2, bk0 bk0Var, String str, eaf eafVar) {
        try {
            n8f s = g9f.s();
            int i3 = bk0Var.a;
            s.b();
            g9f.r((g9f) s.b, i3);
            String str2 = bk0Var.c;
            s.b();
            g9f.o((g9f) s.b, str2);
            int i4 = bk0Var.b;
            if (i4 != 0) {
                s.b();
                g9f.p((g9f) s.b, i4);
            }
            if (i != 0) {
                s.b();
                g9f.q((g9f) s.b, i);
            }
            if (str != null) {
                s.b();
                g9f.n((g9f) s.b, str);
            }
            u6f u = g7f.u();
            u.c(s);
            u.b();
            g7f.t((g7f) u.b, i2);
            if (!eafVar.equals(eaf.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                g7f.p((g7f) u.b, eafVar);
            }
            return (g7f) u.a();
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static g8f c(int i, eaf eafVar) {
        try {
            o7f s = g8f.s();
            s.b();
            g8f.r((g8f) s.b, i);
            if (!eafVar.equals(eaf.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                g8f.o((g8f) s.b, eafVar);
            }
            return (g8f) s.a();
        } catch (Exception e) {
            z6e.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
