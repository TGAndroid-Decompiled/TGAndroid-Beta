package defpackage;
public abstract class nwg {
    public static final int a = 0;

    static {
        int i = swg.G;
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
            int i = mug.a;
            if (str.length() > 40) {
                return str.substring(0, 40);
            }
            return str;
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static ouh b(int i, int i2, zj0 zj0Var, String str, mxh mxhVar) {
        try {
            vvh s = owh.s();
            int i3 = zj0Var.a;
            s.b();
            owh.r((owh) s.b, i3);
            String str2 = zj0Var.c;
            s.b();
            owh.o((owh) s.b, str2);
            int i4 = zj0Var.b;
            if (i4 != 0) {
                s.b();
                owh.p((owh) s.b, i4);
            }
            if (i != 0) {
                s.b();
                owh.q((owh) s.b, i);
            }
            if (str != null) {
                s.b();
                owh.n((owh) s.b, str);
            }
            cuh u = ouh.u();
            u.c(s);
            u.b();
            ouh.t((ouh) u.b, i2);
            if (!mxhVar.equals(mxh.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                ouh.p((ouh) u.b, mxhVar);
            }
            return (ouh) u.a();
        } catch (Throwable th) {
            mug.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static ovh c(int i, mxh mxhVar) {
        try {
            wuh s = ovh.s();
            s.b();
            ovh.r((ovh) s.b, i);
            if (!mxhVar.equals(mxh.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                ovh.o((ovh) s.b, mxhVar);
            }
            return (ovh) s.a();
        } catch (Exception e) {
            mug.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
