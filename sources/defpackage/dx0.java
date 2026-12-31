package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class dx0 implements bqa {
    public final byte a;
    public final Object b;

    public dx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void P(int i, boolean z) {
        jl6 jl6Var;
        p48 p48Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tx0 tx0Var = ((cy0) obj).x;
                if (i > pm.M(20.0f)) {
                    tx0Var.d(tx0Var.getTopActionBarOffsetY() + (-tx0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                tl6 tl6Var = (tl6) obj;
                if (i > pm.M(20.0f) && tl6Var.H1()) {
                    pm.x1(tl6Var.fragmentView);
                }
                if (i <= pm.M(20.0f) && (jl6Var = tl6Var.X) != null) {
                    jl6Var.run();
                    tl6Var.X = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= pm.M(20.0f) && (p48Var = passcodeActivity.X) != null) {
                    p48Var.run();
                    passcodeActivity.X = null;
                    return;
                }
                return;
            default:
                x3g x3gVar = (x3g) obj;
                if (i <= pm.M(20.0f)) {
                    i = 0;
                }
                x3gVar.n = i;
                x3gVar.onInsets(x3gVar.r, x3gVar.s, x3gVar.w, x3gVar.x);
                return;
        }
    }
}
