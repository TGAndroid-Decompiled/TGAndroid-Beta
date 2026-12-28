package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ox0 implements yua {
    public final byte a;
    public final Object b;

    public ox0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void R(int i, boolean z) {
        fo6 fo6Var;
        h78 h78Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ey0 ey0Var = ((ny0) obj).x;
                if (i > nm.M(20.0f)) {
                    ey0Var.d(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                po6 po6Var = (po6) obj;
                if (i > nm.M(20.0f) && po6Var.H1()) {
                    nm.x1(po6Var.fragmentView);
                }
                if (i <= nm.M(20.0f) && (fo6Var = po6Var.X) != null) {
                    fo6Var.run();
                    po6Var.X = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= nm.M(20.0f) && (h78Var = passcodeActivity.X) != null) {
                    h78Var.run();
                    passcodeActivity.X = null;
                    return;
                }
                return;
            default:
                jsf jsfVar = (jsf) obj;
                if (i <= nm.M(20.0f)) {
                    i = 0;
                }
                jsfVar.n = i;
                jsfVar.onInsets(jsfVar.r, jsfVar.s, jsfVar.w, jsfVar.x);
                return;
        }
    }
}
