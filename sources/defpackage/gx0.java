package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class gx0 implements ava {
    public final byte a;
    public final Object b;

    public gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void M(int i, boolean z) {
        cn6 cn6Var;
        w58 w58Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wx0 wx0Var = ((fy0) obj).x;
                if (i > am.M(20.0f)) {
                    wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                nn6 nn6Var = (nn6) obj;
                if (i > am.M(20.0f) && nn6Var.t1()) {
                    am.w1(nn6Var.fragmentView);
                }
                if (i <= am.M(20.0f) && (cn6Var = nn6Var.U) != null) {
                    cn6Var.run();
                    nn6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= am.M(20.0f) && (w58Var = passcodeActivity.U) != null) {
                    w58Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                m3d m3dVar = (m3d) obj;
                if (i <= am.M(20.0f)) {
                    i = 0;
                }
                m3dVar.n = i;
                m3dVar.onInsets(m3dVar.r, m3dVar.s, m3dVar.w, m3dVar.x);
                return;
        }
    }
}
