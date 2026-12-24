package defpackage;

import android.view.View;
public final class bl3 {
    public final byte a;
    public final cl3 b;
    public final View c;

    public bl3(cl3 cl3Var, View view, byte b) {
        this.a = b;
        this.b = cl3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof jj3) {
                    cl3Var.P0.F0.i((jj3) view, false);
                    if (z) {
                        bm.h3(new vc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof jj3) {
                    cl3Var.P0.F0.i((jj3) view, false);
                    if (z) {
                        bm.h3(new vc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
