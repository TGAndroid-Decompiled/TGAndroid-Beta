package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class jw0 implements rra {
    public final byte a;
    public final Object b;

    public jw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void L(int i, boolean z) {
        lk6 lk6Var;
        r28 r28Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zw0 zw0Var = ((ix0) obj).x;
                if (i > gl.M(20.0f)) {
                    zw0Var.d(zw0Var.getTopActionBarOffsetY() + (-zw0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                xk6 xk6Var = (xk6) obj;
                if (i > gl.M(20.0f) && xk6Var.r1()) {
                    gl.u1(xk6Var.fragmentView);
                }
                if (i <= gl.M(20.0f) && (lk6Var = xk6Var.U) != null) {
                    lk6Var.run();
                    xk6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= gl.M(20.0f) && (r28Var = passcodeActivity.U) != null) {
                    r28Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                g0d g0dVar = (g0d) obj;
                if (i <= gl.M(20.0f)) {
                    i = 0;
                }
                g0dVar.n = i;
                g0dVar.onInsets(g0dVar.r, g0dVar.s, g0dVar.w, g0dVar.x);
                return;
        }
    }
}
