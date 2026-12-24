package defpackage;

import android.text.TextUtils;
public final class sh9 implements kyc {
    public final byte a;
    public final bi9 b;
    public final String c;

    public sh9(bi9 bi9Var, String str, byte b) {
        this.a = b;
        this.b = bi9Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        bi9 bi9Var = this.b;
        kg9 kg9Var = (kg9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(bi9Var.d, str)) {
                    if (bi9Var.x0 == null) {
                        z = true;
                    }
                    bi9Var.x0 = kg9Var;
                    if (!bi9Var.z0) {
                        if (z) {
                            bi9Var.w0.a(kg9Var);
                            bi9Var.invalidate();
                            return;
                        }
                        bi9Var.i1(kg9Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(bi9Var.e, str)) {
                    bi9Var.y0 = kg9Var;
                    if (bi9Var.z0 && bi9Var.A0 && bi9Var.E0) {
                        bi9Var.E0 = false;
                        bi9Var.D0 = System.currentTimeMillis() + 60000;
                        bi9Var.F2 = -1;
                    }
                    if (bi9Var.z0) {
                        bi9Var.i1(kg9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
