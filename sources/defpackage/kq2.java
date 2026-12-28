package defpackage;

import android.os.Bundle;
public final class kq2 implements Runnable {
    public final byte a;
    public final tq2 b;

    public kq2(tq2 tq2Var, byte b) {
        this.a = b;
        this.b = tq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tq2 tq2Var = this.b;
        switch (b) {
            case 0:
                tq2Var.t1.d.i3.g1(1, tq2Var.N1.b);
                tq2Var.k1.a(false, true);
                tq2Var.s0 = true;
                iv4 iv4Var = tq2Var.w1;
                nm.x1(iv4Var.r);
                iv4Var.r.clearFocus();
                return;
            case 1:
                tq2Var.v1.d.i3.g1(1, tq2Var.N1.b);
                tq2Var.l1.a(false, true);
                tq2Var.s0 = true;
                iv4 iv4Var2 = tq2Var.x1;
                nm.x1(iv4Var2.r);
                iv4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", tq2Var.n1);
                tq2Var.s1.presentFragment(new tp2(bundle));
                tq2Var.dismiss();
                return;
        }
    }
}
