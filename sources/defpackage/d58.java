package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class d58 extends yz3 {
    public final o58 A1;
    public final int z1;

    public d58(o58 o58Var, Context context, br5 br5Var, int i) {
        super(br5Var, context, false, false);
        this.A1 = o58Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        nlb nlbVar = ((rkb) this.A1).f2;
        Activity activity = nlbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    nlbVar.z2 = (f33) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                nlbVar.z2 = (f33) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override
    public final boolean y0(Integer num) {
        j58 j58Var = this.A1.s0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < j58Var.getChildCount(); i2++) {
                if (j58Var.getChildAt(i2) instanceof rc9) {
                    i++;
                }
            }
            int f = ij7.s1(this.a).n4.G1.f();
            my0 my0Var = this.c;
            if (i >= f && !wkc.h(this.a).p()) {
                String G = fi6.G(ij7.s1(this.a).n4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(2131624214, fi6.M0(2131748920, null), bm.Q2(G, vxb.Rc, 0, new ty3(this, (byte) 0), this.H0)).k(true);
                return false;
            } else if (i >= ij7.s1(this.a).n4.H1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(2131623982, fi6.M0(2131748696, "LimitReached"), fi6.G(ij7.s1(this.a).n4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d58.z0(java.lang.Integer):boolean");
    }
}
