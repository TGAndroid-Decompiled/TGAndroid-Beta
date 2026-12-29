package defpackage;

import android.text.TextUtils;
public final class ha9 implements ubf {
    public final byte a;
    public final pa9 b;
    public final String c;

    public ha9(pa9 pa9Var, String str, byte b) {
        this.a = b;
        this.b = pa9Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        pa9 pa9Var = this.b;
        z89 z89Var = (z89) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(pa9Var.d, str)) {
                    if (pa9Var.x0 == null) {
                        z = true;
                    }
                    pa9Var.x0 = z89Var;
                    if (!pa9Var.z0) {
                        if (z) {
                            pa9Var.w0.a(z89Var);
                            pa9Var.invalidate();
                            return;
                        }
                        pa9Var.i1(z89Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(pa9Var.e, str)) {
                    pa9Var.y0 = z89Var;
                    if (pa9Var.z0 && pa9Var.A0 && pa9Var.E0) {
                        pa9Var.E0 = false;
                        pa9Var.D0 = System.currentTimeMillis() + 60000;
                        pa9Var.K2 = -1;
                    }
                    if (pa9Var.z0) {
                        pa9Var.i1(z89Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
