package defpackage;

import android.os.Bundle;
public final class ds2 implements Runnable {
    public final byte a;
    public final ns2 b;

    public ds2(ns2 ns2Var, byte b) {
        this.a = b;
        this.b = ns2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns2 ns2Var = this.b;
        switch (b) {
            case 0:
                ns2Var.t1.d.j3.g1(1, ns2Var.N1.b);
                ns2Var.k1.a(false, true);
                ns2Var.s0 = true;
                ky4 ky4Var = ns2Var.w1;
                cm.w1(ky4Var.r);
                ky4Var.r.clearFocus();
                return;
            case 1:
                ns2Var.v1.d.j3.g1(1, ns2Var.N1.b);
                ns2Var.l1.a(false, true);
                ns2Var.s0 = true;
                ky4 ky4Var2 = ns2Var.x1;
                cm.w1(ky4Var2.r);
                ky4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", ns2Var.n1);
                ns2Var.s1.presentFragment(new nr2(bundle));
                ns2Var.dismiss();
                return;
        }
    }
}
