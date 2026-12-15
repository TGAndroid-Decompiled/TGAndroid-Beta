package defpackage;

import android.view.View;
public final class cl3 {
    public final byte a;
    public final dl3 b;
    public final View c;

    public cl3(dl3 dl3Var, View view, byte b) {
        this.a = b;
        this.b = dl3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        dl3 dl3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof kj3) {
                    dl3Var.P0.F0.i((kj3) view, false);
                    if (z) {
                        bm.g3(new vc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof kj3) {
                    dl3Var.P0.F0.i((kj3) view, false);
                    if (z) {
                        bm.g3(new vc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
