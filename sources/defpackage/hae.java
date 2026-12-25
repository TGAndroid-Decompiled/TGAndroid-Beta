package defpackage;
public abstract class hae {
    public static final int a = 0;

    static {
        int i = mae.G;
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
            int i = f8e.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static k8f b(int i, int i2, bl0 bl0Var, String str, ibf ibfVar) {
        try {
            r9f s = kaf.s();
            int i3 = bl0Var.a;
            s.b();
            kaf.r((kaf) s.b, i3);
            String str2 = bl0Var.c;
            s.b();
            kaf.o((kaf) s.b, str2);
            int i4 = bl0Var.b;
            if (i4 != 0) {
                s.b();
                kaf.p((kaf) s.b, i4);
            }
            if (i != 0) {
                s.b();
                kaf.q((kaf) s.b, i);
            }
            if (str != null) {
                s.b();
                kaf.n((kaf) s.b, str);
            }
            y7f u = k8f.u();
            u.c(s);
            u.b();
            k8f.t((k8f) u.b, i2);
            if (!ibfVar.equals(ibf.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                k8f.p((k8f) u.b, ibfVar);
            }
            return (k8f) u.a();
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static k9f c(int i, ibf ibfVar) {
        try {
            s8f s = k9f.s();
            s.b();
            k9f.r((k9f) s.b, i);
            if (!ibfVar.equals(ibf.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                k9f.o((k9f) s.b, ibfVar);
            }
            return (k9f) s.a();
        } catch (Exception e) {
            f8e.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
