package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class j58 extends b04 {
    public final u58 A1;
    public final int z1;

    public j58(u58 u58Var, Context context, gr5 gr5Var, int i) {
        super(gr5Var, context, false, false);
        this.A1 = u58Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        zlb zlbVar = ((dlb) this.A1).f2;
        Activity activity = zlbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    zlbVar.z2 = (f33) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                zlbVar.z2 = (f33) runnable;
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
        p58 p58Var = this.A1.s0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < p58Var.getChildCount(); i2++) {
                if (p58Var.getChildAt(i2) instanceof xc9) {
                    i++;
                }
            }
            int f = oj7.s1(this.a).n4.G1.f();
            my0 my0Var = this.c;
            if (i >= f && !ilc.h(this.a).p()) {
                String G = ki6.G(oj7.s1(this.a).n4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(2131624214, ki6.M0(2131748920, null), bm.Q2(G, gyb.Rc, 0, new wy3(this, (byte) 0), this.H0)).k(true);
                return false;
            } else if (i >= oj7.s1(this.a).n4.H1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(2131623982, ki6.M0(2131748696, "LimitReached"), ki6.G(oj7.s1(this.a).n4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j58.z0(java.lang.Integer):boolean");
    }
}
