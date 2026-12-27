package defpackage;

import android.text.TextUtils;
public final class nh9 implements qhe {
    public final byte a;
    public final vh9 b;
    public final String c;

    public nh9(vh9 vh9Var, String str, byte b) {
        this.a = b;
        this.b = vh9Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        vh9 vh9Var = this.b;
        fg9 fg9Var = (fg9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(vh9Var.d, str)) {
                    if (vh9Var.x0 == null) {
                        z = true;
                    }
                    vh9Var.x0 = fg9Var;
                    if (!vh9Var.z0) {
                        if (z) {
                            vh9Var.w0.a(fg9Var);
                            vh9Var.invalidate();
                            return;
                        }
                        vh9Var.i1(fg9Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(vh9Var.e, str)) {
                    vh9Var.y0 = fg9Var;
                    if (vh9Var.z0 && vh9Var.A0 && vh9Var.E0) {
                        vh9Var.E0 = false;
                        vh9Var.D0 = System.currentTimeMillis() + 60000;
                        vh9Var.F2 = -1;
                    }
                    if (vh9Var.z0) {
                        vh9Var.i1(fg9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
