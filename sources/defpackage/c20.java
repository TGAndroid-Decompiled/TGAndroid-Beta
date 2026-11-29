package defpackage;

import android.widget.FrameLayout;
public final class c20 implements Runnable {
    public final byte a;
    public final i30 b;
    public final bw5 c;

    public c20(i30 i30Var, bw5 bw5Var, byte b) {
        this.a = b;
        this.b = i30Var;
        this.c = bw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bw5 bw5Var = this.c;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                bw5Var.u();
                i30Var.K0(1);
                return;
            case 1:
                bw5Var.u();
                i30Var.K0(2);
                return;
            case 2:
                bw5Var.u();
                i30Var.K0(4);
                return;
            case 3:
                bw5Var.u();
                i30Var.K0(7);
                return;
            default:
                i30Var.P0(true);
                ht2.v(null, 2131753873, new d41((FrameLayout) i30Var.b, i30Var.J0), 2131624185, 36);
                bw5Var.u();
                return;
        }
    }
}
