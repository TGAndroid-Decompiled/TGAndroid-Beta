package defpackage;

import android.text.TextUtils;
public final class g89 implements glc {
    public final byte a;
    public final o89 b;
    public final String c;

    public g89(o89 o89Var, String str, byte b) {
        this.a = b;
        this.b = o89Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        o89 o89Var = this.b;
        a79 a79Var = (a79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(o89Var.d, str)) {
                    if (o89Var.u0 == null) {
                        z = true;
                    }
                    o89Var.u0 = a79Var;
                    if (!o89Var.w0) {
                        if (z) {
                            o89Var.t0.a(a79Var);
                            o89Var.invalidate();
                            return;
                        }
                        o89Var.i1(a79Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(o89Var.e, str)) {
                    o89Var.v0 = a79Var;
                    if (o89Var.w0 && o89Var.x0 && o89Var.B0) {
                        o89Var.B0 = false;
                        o89Var.A0 = System.currentTimeMillis() + 60000;
                        o89Var.C2 = -1;
                    }
                    if (o89Var.w0) {
                        o89Var.i1(a79Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
