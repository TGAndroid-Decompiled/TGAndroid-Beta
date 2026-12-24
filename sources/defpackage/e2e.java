package defpackage;
public abstract class e2e {
    public static final int a = 0;

    static {
        int i = j2e.D;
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
            int i = d0e.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static h0f b(int i, int i2, pj0 pj0Var, String str, f3f f3fVar) {
        try {
            o1f s = h2f.s();
            int i3 = pj0Var.a;
            s.b();
            h2f.r((h2f) s.b, i3);
            String str2 = pj0Var.c;
            s.b();
            h2f.o((h2f) s.b, str2);
            int i4 = pj0Var.b;
            if (i4 != 0) {
                s.b();
                h2f.p((h2f) s.b, i4);
            }
            if (i != 0) {
                s.b();
                h2f.q((h2f) s.b, i);
            }
            if (str != null) {
                s.b();
                h2f.n((h2f) s.b, str);
            }
            vze u = h0f.u();
            u.c(s);
            u.b();
            h0f.t((h0f) u.b, i2);
            if (!f3fVar.equals(f3f.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                h0f.p((h0f) u.b, f3fVar);
            }
            return (h0f) u.a();
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static h1f c(int i, f3f f3fVar) {
        try {
            p0f s = h1f.s();
            s.b();
            h1f.r((h1f) s.b, i);
            if (!f3fVar.equals(f3f.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                h1f.o((h1f) s.b, f3fVar);
            }
            return (h1f) s.a();
        } catch (Exception e) {
            d0e.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
