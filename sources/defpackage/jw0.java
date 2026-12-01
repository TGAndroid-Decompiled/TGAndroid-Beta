package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class jw0 implements ura {
    public final byte a;
    public final Object b;

    public jw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void L(int i, boolean z) {
        mk6 mk6Var;
        u28 u28Var;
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
                yk6 yk6Var = (yk6) obj;
                if (i > gl.M(20.0f) && yk6Var.r1()) {
                    gl.u1(yk6Var.fragmentView);
                }
                if (i <= gl.M(20.0f) && (mk6Var = yk6Var.U) != null) {
                    mk6Var.run();
                    yk6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= gl.M(20.0f) && (u28Var = passcodeActivity.U) != null) {
                    u28Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                j0d j0dVar = (j0d) obj;
                if (i <= gl.M(20.0f)) {
                    i = 0;
                }
                j0dVar.n = i;
                j0dVar.onInsets(j0dVar.r, j0dVar.s, j0dVar.w, j0dVar.x);
                return;
        }
    }
}
