package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class f38 extends iz3 {
    public final q38 A1;
    public final int z1;

    public f38(q38 q38Var, Context context, dp5 dp5Var, int i) {
        super(dp5Var, context, false, false);
        this.A1 = q38Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        kjb kjbVar = ((oib) this.A1).e2;
        Activity activity = kjbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    kjbVar.z2 = (kn3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                kjbVar.z2 = (kn3) runnable;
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
        l38 l38Var = this.A1.r0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < l38Var.getChildCount(); i2++) {
                if (l38Var.getChildAt(i2) instanceof ta9) {
                    i++;
                }
            }
            int f = qh7.s1(this.a).n4.I1.f();
            hy0 hy0Var = this.c;
            if (i >= f && !uic.h(this.a).p()) {
                String G = fg6.G(qh7.s1(this.a).n4.J1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    hy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new h41(hy0Var, this.H0).I(2131624214, fg6.M0(2131748946, null), ul.P2(G, svb.Xc, 0, new dy3(this, (byte) 0), this.H0)).k(true);
                return false;
            } else if (i >= qh7.s1(this.a).n4.J1.f()) {
                try {
                    hy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new h41(hy0Var, this.H0).I(2131623982, fg6.M0(2131748722, "LimitReached"), fg6.G(qh7.s1(this.a).n4.J1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f38.z0(java.lang.Integer):boolean");
    }
}
