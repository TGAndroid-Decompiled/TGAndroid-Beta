package defpackage;

import android.view.View;
public final class ro5 implements pz4, we, x78 {
    public final byte a;
    public final ep5 b;

    public ro5(ep5 ep5Var, byte b) {
        this.a = b;
        this.b = ep5Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        int i = cn.J0(rqdVar, false).d;
        ep5 ep5Var = this.b;
        ep5Var.q0 = i;
        fb1 fb1Var = ep5Var.J;
        if (fb1Var != null) {
            fb1Var.setPadding(0, 0, 0, i);
        }
        ep5Var.s0();
        ep5Var.q0();
        return rqd.b;
    }

    @Override
    public final void a(int i) {
        ep5 ep5Var = this.b;
        ep5Var.b.a(Math.min(i, ep5Var.g0));
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ep5 ep5Var = this.b;
        switch (b) {
            case 1:
                ep5Var.A0();
                return;
            default:
                ep5Var.finishFragment();
                return;
        }
    }
}
