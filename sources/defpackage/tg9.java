package defpackage;

import android.text.TextUtils;
public final class tg9 implements cxc {
    public final byte a;
    public final bh9 b;
    public final String c;

    public tg9(bh9 bh9Var, String str, byte b) {
        this.a = b;
        this.b = bh9Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        String str = this.c;
        bh9 bh9Var = this.b;
        kf9 kf9Var = (kf9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(bh9Var.d, str)) {
                    if (bh9Var.x0 == null) {
                        z = true;
                    }
                    bh9Var.x0 = kf9Var;
                    if (!bh9Var.z0) {
                        if (z) {
                            bh9Var.w0.a(kf9Var);
                            bh9Var.invalidate();
                            return;
                        }
                        bh9Var.i1(kf9Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (TextUtils.equals(bh9Var.e, str)) {
                    bh9Var.y0 = kf9Var;
                    if (bh9Var.z0 && bh9Var.A0 && bh9Var.E0) {
                        bh9Var.E0 = false;
                        bh9Var.D0 = System.currentTimeMillis() + 60000;
                        bh9Var.F2 = -1;
                    }
                    if (bh9Var.z0) {
                        bh9Var.i1(kf9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
