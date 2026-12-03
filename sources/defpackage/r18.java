package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class r18 extends dz3 {
    public final c28 A1;
    public final int z1;

    public r18(c28 c28Var, Context context, qo5 qo5Var, int i) {
        super(qo5Var, context, false, false);
        this.A1 = c28Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        ohb ohbVar = ((sgb) this.A1).y2;
        Activity activity = ohbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    ohbVar.z2 = (fn3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                ohbVar.z2 = (fn3) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void g0() {
        this.A1.S0(this.z1);
    }

    @Override
    public final boolean y0(Integer num) {
        x18 x18Var = this.A1.L0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < x18Var.getChildCount(); i2++) {
                if (x18Var.getChildAt(i2) instanceof c99) {
                    i++;
                }
            }
            int f = ah7.s1(this.a).n4.H1.f();
            cy0 cy0Var = this.c;
            if (i >= f && !ygc.h(this.a).p()) {
                String G = qf6.G(ah7.s1(this.a).n4.I1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    cy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new c41(cy0Var, this.H0).I(2131624213, qf6.M0(2131748945, null), pl.P2(G, wtb.Xc, 0, new yx3(this, (byte) 0), this.H0)).k(true);
                return false;
            } else if (i >= ah7.s1(this.a).n4.I1.f()) {
                try {
                    cy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new c41(cy0Var, this.H0).I(2131623982, qf6.M0(2131748721, "LimitReached"), qf6.G(ah7.s1(this.a).n4.I1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r18.z0(java.lang.Integer):boolean");
    }
}
