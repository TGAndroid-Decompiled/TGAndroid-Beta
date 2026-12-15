package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class gx0 implements owa {
    public final byte a;
    public final Object b;

    public gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void M(int i, boolean z) {
        do6 do6Var;
        d78 d78Var;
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
                no6 no6Var = (no6) obj;
                if (i > bm.M(20.0f) && no6Var.t1()) {
                    bm.w1(no6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (do6Var = no6Var.U) != null) {
                    do6Var.run();
                    no6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (d78Var = passcodeActivity.U) != null) {
                    d78Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                t5d t5dVar = (t5d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                t5dVar.n = i;
                t5dVar.onInsets(t5dVar.r, t5dVar.s, t5dVar.w, t5dVar.x);
                return;
        }
    }
}
