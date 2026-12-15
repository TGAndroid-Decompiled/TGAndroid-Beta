package defpackage;

import android.view.KeyEvent;
public final class ig8 implements dy4, m8, bk {
    public final byte a;
    public final mg8 b;

    public ig8(mg8 mg8Var, byte b) {
        this.a = b;
        this.b = mg8Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        mg8 mg8Var = this.b;
        switch (b) {
            case 3:
                mg8Var.b0(mg8Var.b, mg8Var.c, z, i);
                mg8Var.finishFragment();
                return;
            default:
                mg8Var.b0(mg8Var.b, mg8Var.c, z, i);
                mg8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(tu6 tu6Var) {
        byte b = this.a;
        mg8 mg8Var = this.b;
        switch (b) {
            case 0:
                return mg8Var.b.containsValue(tu6Var);
            default:
                return mg8Var.b.containsValue(tu6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        mg8 mg8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (mg8Var = this.b).L) != null && o8Var.isShowing()) {
            mg8Var.L.d(true);
        }
    }
}
