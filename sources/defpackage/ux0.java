package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ux0 implements k4b {
    public final byte a;
    public final Object b;

    public ux0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void Q(int i, boolean z) {
        jt6 jt6Var;
        rd8 rd8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ky0 ky0Var = ((ty0) obj).x;
                if (i > cm.M(20.0f)) {
                    ky0Var.d(ky0Var.getTopActionBarOffsetY() + (-ky0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                ut6 ut6Var = (ut6) obj;
                if (i > cm.M(20.0f) && ut6Var.A1()) {
                    cm.w1(ut6Var.fragmentView);
                }
                if (i <= cm.M(20.0f) && (jt6Var = ut6Var.X) != null) {
                    jt6Var.run();
                    ut6Var.X = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= cm.M(20.0f) && (rd8Var = passcodeActivity.X) != null) {
                    rd8Var.run();
                    passcodeActivity.X = null;
                    return;
                }
                return;
            default:
                bgd bgdVar = (bgd) obj;
                if (i <= cm.M(20.0f)) {
                    i = 0;
                }
                bgdVar.n = i;
                bgdVar.onInsets(bgdVar.r, bgdVar.s, bgdVar.w, bgdVar.x);
                return;
        }
    }
}
