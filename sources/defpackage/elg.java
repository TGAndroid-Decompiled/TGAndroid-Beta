package defpackage;
public abstract class elg {
    public static final int a = 0;

    static {
        int i = jlg.G;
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
            int i = djg.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static gjh b(int i, int i2, fk0 fk0Var, String str, emh emhVar) {
        try {
            nkh s = glh.s();
            int i3 = fk0Var.a;
            s.b();
            glh.r((glh) s.b, i3);
            String str2 = fk0Var.c;
            s.b();
            glh.o((glh) s.b, str2);
            int i4 = fk0Var.b;
            if (i4 != 0) {
                s.b();
                glh.p((glh) s.b, i4);
            }
            if (i != 0) {
                s.b();
                glh.q((glh) s.b, i);
            }
            if (str != null) {
                s.b();
                glh.n((glh) s.b, str);
            }
            uih u = gjh.u();
            u.c(s);
            u.b();
            gjh.t((gjh) u.b, i2);
            if (!emhVar.equals(emh.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                gjh.p((gjh) u.b, emhVar);
            }
            return (gjh) u.a();
        } catch (Throwable th) {
            djg.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static gkh c(int i, emh emhVar) {
        try {
            ojh s = gkh.s();
            s.b();
            gkh.r((gkh) s.b, i);
            if (!emhVar.equals(emh.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                gkh.o((gkh) s.b, emhVar);
            }
            return (gkh) s.a();
        } catch (Exception e) {
            djg.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
