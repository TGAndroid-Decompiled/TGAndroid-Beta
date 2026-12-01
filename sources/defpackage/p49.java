package defpackage;

import android.text.TextUtils;
public final class p49 implements shc {
    public final byte a;
    public final x49 b;
    public final String c;

    public p49(x49 x49Var, String str, byte b) {
        this.a = b;
        this.b = x49Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        x49 x49Var = this.b;
        i39 i39Var = (i39) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(x49Var.d, str)) {
                    if (x49Var.u0 == null) {
                        z = true;
                    }
                    x49Var.u0 = i39Var;
                    if (!x49Var.w0) {
                        if (z) {
                            x49Var.t0.a(i39Var);
                            x49Var.invalidate();
                            return;
                        }
                        x49Var.i1(i39Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(x49Var.e, str)) {
                    x49Var.v0 = i39Var;
                    if (x49Var.w0 && x49Var.x0 && x49Var.B0) {
                        x49Var.B0 = false;
                        x49Var.A0 = System.currentTimeMillis() + 60000;
                        x49Var.C2 = -1;
                    }
                    if (x49Var.w0) {
                        x49Var.i1(i39Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
