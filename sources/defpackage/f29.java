package defpackage;

import android.text.TextUtils;
public final class f29 implements gfc {
    public final byte a;
    public final n29 b;
    public final String c;

    public f29(n29 n29Var, String str, byte b) {
        this.a = b;
        this.b = n29Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        n29 n29Var = this.b;
        y09 y09Var = (y09) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(n29Var.d, str)) {
                    if (n29Var.u0 == null) {
                        z = true;
                    }
                    n29Var.u0 = y09Var;
                    if (!n29Var.w0) {
                        if (z) {
                            n29Var.t0.a(y09Var);
                            n29Var.invalidate();
                            return;
                        }
                        n29Var.i1(y09Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(n29Var.e, str)) {
                    n29Var.v0 = y09Var;
                    if (n29Var.w0 && n29Var.x0 && n29Var.B0) {
                        n29Var.B0 = false;
                        n29Var.A0 = System.currentTimeMillis() + 60000;
                        n29Var.C2 = -1;
                    }
                    if (n29Var.w0) {
                        n29Var.i1(y09Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
