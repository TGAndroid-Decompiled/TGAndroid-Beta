package defpackage;

import android.text.TextUtils;
public final class h59 implements pic {
    public final byte a;
    public final p59 b;
    public final String c;

    public h59(p59 p59Var, String str, byte b) {
        this.a = b;
        this.b = p59Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        p59 p59Var = this.b;
        z39 z39Var = (z39) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(p59Var.d, str)) {
                    if (p59Var.u0 == null) {
                        z = true;
                    }
                    p59Var.u0 = z39Var;
                    if (!p59Var.w0) {
                        if (z) {
                            p59Var.t0.a(z39Var);
                            p59Var.invalidate();
                            return;
                        }
                        p59Var.i1(z39Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(p59Var.e, str)) {
                    p59Var.v0 = z39Var;
                    if (p59Var.w0 && p59Var.x0 && p59Var.B0) {
                        p59Var.B0 = false;
                        p59Var.A0 = System.currentTimeMillis() + 60000;
                        p59Var.C2 = -1;
                    }
                    if (p59Var.w0) {
                        p59Var.i1(z39Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
