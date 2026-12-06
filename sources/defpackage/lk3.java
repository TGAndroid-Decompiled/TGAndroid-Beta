package defpackage;

import android.view.View;
public final class lk3 {
    public final byte a;
    public final mk3 b;
    public final View c;

    public lk3(mk3 mk3Var, View view, byte b) {
        this.a = b;
        this.b = mk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        mk3 mk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof si3) {
                    mk3Var.P0.F0.i((si3) view, false);
                    if (z) {
                        ul.f3(new uc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof si3) {
                    mk3Var.P0.F0.i((si3) view, false);
                    if (z) {
                        ul.f3(new uc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
