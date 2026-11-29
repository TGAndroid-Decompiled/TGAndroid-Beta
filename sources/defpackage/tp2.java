package defpackage;

import android.os.Bundle;
public final class tp2 implements Runnable {
    public final byte a;
    public final dq2 b;

    public tp2(dq2 dq2Var, byte b) {
        this.a = b;
        this.b = dq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dq2 dq2Var = this.b;
        switch (b) {
            case 0:
                dq2Var.u1.d.f3.g1(1, dq2Var.O1.b);
                dq2Var.l1.a(false, true);
                dq2Var.r0 = true;
                tr4 tr4Var = dq2Var.x1;
                hm.t1(tr4Var.r);
                tr4Var.r.clearFocus();
                return;
            case 1:
                dq2Var.w1.d.f3.g1(1, dq2Var.O1.b);
                dq2Var.m1.a(false, true);
                dq2Var.r0 = true;
                tr4 tr4Var2 = dq2Var.y1;
                hm.t1(tr4Var2.r);
                tr4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", dq2Var.o1);
                dq2Var.t1.presentFragment(new dp2(bundle));
                dq2Var.dismiss();
                return;
        }
    }
}
