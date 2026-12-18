package defpackage;

import android.view.KeyEvent;
public final class bn8 implements h25, m8, ck {
    public final byte a;
    public final fn8 b;

    public bn8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 3:
                fn8Var.h0(fn8Var.b, fn8Var.c, z, i);
                fn8Var.finishFragment();
                return;
            default:
                fn8Var.h0(fn8Var.b, fn8Var.c, z, i);
                fn8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(p07 p07Var) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                return fn8Var.b.containsValue(p07Var);
            default:
                return fn8Var.b.containsValue(p07Var);
        }
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        fn8 fn8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (fn8Var = this.b).O) != null && o8Var.isShowing()) {
            fn8Var.O.d(true);
        }
    }
}
