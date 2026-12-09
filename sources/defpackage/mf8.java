package defpackage;

import android.view.KeyEvent;
public final class mf8 implements px4, m8, bk {
    public final byte a;
    public final qf8 b;

    public mf8(qf8 qf8Var, byte b) {
        this.a = b;
        this.b = qf8Var;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        qf8 qf8Var = this.b;
        switch (b) {
            case 3:
                qf8Var.a0(qf8Var.b, qf8Var.c, z, i);
                qf8Var.finishFragment();
                return;
            default:
                qf8Var.a0(qf8Var.b, qf8Var.c, z, i);
                qf8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(hu6 hu6Var) {
        byte b = this.a;
        qf8 qf8Var = this.b;
        switch (b) {
            case 0:
                return qf8Var.b.containsValue(hu6Var);
            default:
                return qf8Var.b.containsValue(hu6Var);
        }
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        qf8 qf8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (qf8Var = this.b).L) != null && o8Var.isShowing()) {
            qf8Var.L.d(true);
        }
    }
}
