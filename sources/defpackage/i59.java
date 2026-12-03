package defpackage;

import android.text.TextUtils;
public final class i59 implements qic {
    public final byte a;
    public final q59 b;
    public final String c;

    public i59(q59 q59Var, String str, byte b) {
        this.a = b;
        this.b = q59Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        q59 q59Var = this.b;
        a49 a49Var = (a49) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(q59Var.d, str)) {
                    if (q59Var.u0 == null) {
                        z = true;
                    }
                    q59Var.u0 = a49Var;
                    if (!q59Var.w0) {
                        if (z) {
                            q59Var.t0.a(a49Var);
                            q59Var.invalidate();
                            return;
                        }
                        q59Var.i1(a49Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(q59Var.e, str)) {
                    q59Var.v0 = a49Var;
                    if (q59Var.w0 && q59Var.x0 && q59Var.B0) {
                        q59Var.B0 = false;
                        q59Var.A0 = System.currentTimeMillis() + 60000;
                        q59Var.C2 = -1;
                    }
                    if (q59Var.w0) {
                        q59Var.i1(a49Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
