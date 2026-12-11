package defpackage;

import android.os.Bundle;
public final class mq2 implements Runnable {
    public final byte a;
    public final wq2 b;

    public mq2(wq2 wq2Var, byte b) {
        this.a = b;
        this.b = wq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wq2 wq2Var = this.b;
        switch (b) {
            case 0:
                wq2Var.q1.d.g3.g1(1, wq2Var.K1.b);
                wq2Var.h1.a(false, true);
                wq2Var.p0 = true;
                zt4 zt4Var = wq2Var.t1;
                am.w1(zt4Var.r);
                zt4Var.r.clearFocus();
                return;
            case 1:
                wq2Var.s1.d.g3.g1(1, wq2Var.K1.b);
                wq2Var.i1.a(false, true);
                wq2Var.p0 = true;
                zt4 zt4Var2 = wq2Var.u1;
                am.w1(zt4Var2.r);
                zt4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", wq2Var.k1);
                wq2Var.p1.presentFragment(new wp2(bundle));
                wq2Var.dismiss();
                return;
        }
    }
}
