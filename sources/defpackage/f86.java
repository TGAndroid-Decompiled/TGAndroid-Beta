package defpackage;

import android.view.KeyEvent;
public final class f86 implements ed, k8 {
    public final byte a;
    public final m86 b;

    public f86(m86 m86Var, byte b) {
        this.a = b;
        this.b = m86Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            m86 m86Var = this.b;
            if (m86Var.s.isShowing()) {
                m86Var.s.d(true);
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        m86 m86Var = this.b;
        switch (b) {
            case 0:
                l86 l86Var = m86Var.r;
                if (l86Var != null) {
                    l86Var.h();
                    return;
                }
                return;
            default:
                l86 l86Var2 = m86Var.r;
                if (l86Var2 != null) {
                    l86Var2.e();
                    return;
                }
                return;
        }
    }
}
