package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class gx0 implements lwa {
    public final byte a;
    public final Object b;

    public gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void M(int i, boolean z) {
        ao6 ao6Var;
        a78 a78Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wx0 wx0Var = ((fy0) obj).x;
                if (i > bm.M(20.0f)) {
                    wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                ko6 ko6Var = (ko6) obj;
                if (i > bm.M(20.0f) && ko6Var.t1()) {
                    bm.w1(ko6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (ao6Var = ko6Var.U) != null) {
                    ao6Var.run();
                    ko6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (a78Var = passcodeActivity.U) != null) {
                    a78Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                p5d p5dVar = (p5d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                p5dVar.n = i;
                p5dVar.onInsets(p5dVar.r, p5dVar.s, p5dVar.w, p5dVar.x);
                return;
        }
    }
}
