package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class gx0 implements iwa {
    public final byte a;
    public final Object b;

    public gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void M(int i, boolean z) {
        yn6 yn6Var;
        x68 x68Var;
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
                io6 io6Var = (io6) obj;
                if (i > bm.M(20.0f) && io6Var.t1()) {
                    bm.w1(io6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (yn6Var = io6Var.U) != null) {
                    yn6Var.run();
                    io6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (x68Var = passcodeActivity.U) != null) {
                    x68Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                f5d f5dVar = (f5d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                f5dVar.n = i;
                f5dVar.onInsets(f5dVar.r, f5dVar.s, f5dVar.w, f5dVar.x);
                return;
        }
    }
}
