package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class sy0 implements i5b {
    public final byte a;
    public final Object b;

    public sy0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void Q(int i, boolean z) {
        qu6 qu6Var;
        ge8 ge8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iz0 iz0Var = ((rz0) obj).x;
                if (i > cn.M(20.0f)) {
                    iz0Var.d(iz0Var.getTopActionBarOffsetY() + (-iz0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                bv6 bv6Var = (bv6) obj;
                if (i > cn.M(20.0f) && bv6Var.H1()) {
                    cn.x1(bv6Var.fragmentView);
                }
                if (i <= cn.M(20.0f) && (qu6Var = bv6Var.X) != null) {
                    qu6Var.run();
                    bv6Var.X = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= cn.M(20.0f) && (ge8Var = passcodeActivity.X) != null) {
                    ge8Var.run();
                    passcodeActivity.X = null;
                    return;
                }
                return;
            default:
                ghd ghdVar = (ghd) obj;
                if (i <= cn.M(20.0f)) {
                    i = 0;
                }
                ghdVar.n = i;
                ghdVar.onInsets(ghdVar.r, ghdVar.s, ghdVar.w, ghdVar.x);
                return;
        }
    }
}
