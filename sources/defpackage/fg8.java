package defpackage;

import android.view.KeyEvent;
public final class fg8 implements by4, m8, bk {
    public final byte a;
    public final jg8 b;

    public fg8(jg8 jg8Var, byte b) {
        this.a = b;
        this.b = jg8Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        jg8 jg8Var = this.b;
        switch (b) {
            case 3:
                jg8Var.b0(jg8Var.b, jg8Var.c, z, i);
                jg8Var.finishFragment();
                return;
            default:
                jg8Var.b0(jg8Var.b, jg8Var.c, z, i);
                jg8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(qu6 qu6Var) {
        byte b = this.a;
        jg8 jg8Var = this.b;
        switch (b) {
            case 0:
                return jg8Var.b.containsValue(qu6Var);
            default:
                return jg8Var.b.containsValue(qu6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        jg8 jg8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (jg8Var = this.b).L) != null && o8Var.isShowing()) {
            jg8Var.L.d(true);
        }
    }
}
