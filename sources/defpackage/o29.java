package defpackage;

import android.text.TextUtils;
public final class o29 implements rfc {
    public final byte a;
    public final w29 b;
    public final String c;

    public o29(w29 w29Var, String str, byte b) {
        this.a = b;
        this.b = w29Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        w29 w29Var = this.b;
        g19 g19Var = (g19) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(w29Var.d, str)) {
                    if (w29Var.u0 == null) {
                        z = true;
                    }
                    w29Var.u0 = g19Var;
                    if (!w29Var.w0) {
                        if (z) {
                            w29Var.t0.a(g19Var);
                            w29Var.invalidate();
                            return;
                        }
                        w29Var.i1(g19Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(w29Var.e, str)) {
                    w29Var.v0 = g19Var;
                    if (w29Var.w0 && w29Var.x0 && w29Var.B0) {
                        w29Var.B0 = false;
                        w29Var.A0 = System.currentTimeMillis() + 60000;
                        w29Var.C2 = -1;
                    }
                    if (w29Var.w0) {
                        w29Var.i1(g19Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
