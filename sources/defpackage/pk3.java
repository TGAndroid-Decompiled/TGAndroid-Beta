package defpackage;

import android.view.View;
public final class pk3 {
    public final byte a;
    public final qk3 b;
    public final View c;

    public pk3(qk3 qk3Var, View view, byte b) {
        this.a = b;
        this.b = qk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        qk3 qk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof yi3) {
                    qk3Var.P0.F0.i((yi3) view, false);
                    if (z) {
                        bm.g3(new vc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof yi3) {
                    qk3Var.P0.F0.i((yi3) view, false);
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
