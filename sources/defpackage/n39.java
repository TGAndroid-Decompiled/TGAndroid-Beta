package defpackage;

import android.text.TextUtils;
public final class n39 implements ngc {
    public final byte a;
    public final v39 b;
    public final String c;

    public n39(v39 v39Var, String str, byte b) {
        this.a = b;
        this.b = v39Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        v39 v39Var = this.b;
        f29 f29Var = (f29) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(v39Var.d, str)) {
                    if (v39Var.u0 == null) {
                        z = true;
                    }
                    v39Var.u0 = f29Var;
                    if (!v39Var.w0) {
                        if (z) {
                            v39Var.t0.a(f29Var);
                            v39Var.invalidate();
                            return;
                        }
                        v39Var.i1(f29Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(v39Var.e, str)) {
                    v39Var.v0 = f29Var;
                    if (v39Var.w0 && v39Var.x0 && v39Var.B0) {
                        v39Var.B0 = false;
                        v39Var.A0 = System.currentTimeMillis() + 60000;
                        v39Var.C2 = -1;
                    }
                    if (v39Var.w0) {
                        v39Var.i1(f29Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
