package defpackage;

import android.text.TextUtils;
public final class c99 implements zmc {
    public final byte a;
    public final k99 b;
    public final String c;

    public c99(k99 k99Var, String str, byte b) {
        this.a = b;
        this.b = k99Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        k99 k99Var = this.b;
        v79 v79Var = (v79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(k99Var.d, str)) {
                    if (k99Var.u0 == null) {
                        z = true;
                    }
                    k99Var.u0 = v79Var;
                    if (!k99Var.w0) {
                        if (z) {
                            k99Var.t0.a(v79Var);
                            k99Var.invalidate();
                            return;
                        }
                        k99Var.i1(v79Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(k99Var.e, str)) {
                    k99Var.v0 = v79Var;
                    if (k99Var.w0 && k99Var.x0 && k99Var.B0) {
                        k99Var.B0 = false;
                        k99Var.A0 = System.currentTimeMillis() + 60000;
                        k99Var.C2 = -1;
                    }
                    if (k99Var.w0) {
                        k99Var.i1(v79Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
