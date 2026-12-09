package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class m48 extends mz3 {
    public final y48 A1;
    public final int z1;

    public m48(y48 y48Var, Context context, hq5 hq5Var, int i) {
        super(hq5Var, context, false, false);
        this.A1 = y48Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        gkb gkbVar = ((kjb) this.A1).e2;
        Activity activity = gkbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    gkbVar.z2 = (v23) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                gkbVar.z2 = (v23) runnable;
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
        s48 s48Var = this.A1.r0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < s48Var.getChildCount(); i2++) {
                if (s48Var.getChildAt(i2) instanceof zb9) {
                    i++;
                }
            }
            int f = xi7.s1(this.a).n4.I1.f();
            my0 my0Var = this.c;
            if (i >= f && !njc.h(this.a).p()) {
                String G = kh6.G(xi7.s1(this.a).n4.J1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(2131624214, kh6.M0(2131748937, null), bm.Q2(G, nwb.Xc, 0, new ux3(this, (byte) 2), this.H0)).k(true);
                return false;
            } else if (i >= xi7.s1(this.a).n4.J1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(2131623982, kh6.M0(2131748713, "LimitReached"), kh6.G(xi7.s1(this.a).n4.J1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m48.z0(java.lang.Integer):boolean");
    }
}
