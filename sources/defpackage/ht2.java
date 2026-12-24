package defpackage;

import android.os.Bundle;
public final class ht2 implements Runnable {
    public final byte a;
    public final qt2 b;

    public ht2(qt2 qt2Var, byte b) {
        this.a = b;
        this.b = qt2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt2 qt2Var = this.b;
        switch (b) {
            case 0:
                qt2Var.t1.d.i3.g1(1, qt2Var.N1.b);
                qt2Var.k1.a(false, true);
                qt2Var.s0 = true;
                oz4 oz4Var = qt2Var.w1;
                cn.x1(oz4Var.r);
                oz4Var.r.clearFocus();
                return;
            case 1:
                qt2Var.v1.d.i3.g1(1, qt2Var.N1.b);
                qt2Var.l1.a(false, true);
                qt2Var.s0 = true;
                oz4 oz4Var2 = qt2Var.x1;
                cn.x1(oz4Var2.r);
                oz4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", qt2Var.n1);
                qt2Var.s1.presentFragment(new qs2(bundle));
                qt2Var.dismiss();
                return;
        }
    }
}
