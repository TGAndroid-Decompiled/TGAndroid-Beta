package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ty0 implements h6b {
    public final byte a;
    public final Object b;

    public ty0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void Q(int i, boolean z) {
        tu6 tu6Var;
        gf8 gf8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jz0 jz0Var = ((sz0) obj).x;
                if (i > cn.M(20.0f)) {
                    jz0Var.d(jz0Var.getTopActionBarOffsetY() + (-jz0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                ev6 ev6Var = (ev6) obj;
                if (i > cn.M(20.0f) && ev6Var.H1()) {
                    cn.x1(ev6Var.fragmentView);
                }
                if (i <= cn.M(20.0f) && (tu6Var = ev6Var.X) != null) {
                    tu6Var.run();
                    ev6Var.X = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= cn.M(20.0f) && (gf8Var = passcodeActivity.X) != null) {
                    gf8Var.run();
                    passcodeActivity.X = null;
                    return;
                }
                return;
            default:
                pid pidVar = (pid) obj;
                if (i <= cn.M(20.0f)) {
                    i = 0;
                }
                pidVar.n = i;
                pidVar.onInsets(pidVar.r, pidVar.s, pidVar.w, pidVar.x);
                return;
        }
    }
}
