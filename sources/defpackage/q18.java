package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class q18 extends cz3 {
    public final b28 A1;
    public final int z1;

    public q18(b28 b28Var, Context context, oo5 oo5Var, int i) {
        super(oo5Var, context, false, false);
        this.A1 = b28Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        nhb nhbVar = ((rgb) this.A1).y2;
        Activity activity = nhbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    nhbVar.z2 = (en3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                nhbVar.z2 = (en3) runnable;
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
        w18 w18Var = this.A1.L0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < w18Var.getChildCount(); i2++) {
                if (w18Var.getChildAt(i2) instanceof b99) {
                    i++;
                }
            }
            int f = yg7.s1(this.a).l4.H1.f();
            by0 by0Var = this.c;
            if (i >= f && !xgc.h(this.a).p()) {
                String G = of6.G(yg7.s1(this.a).l4.I1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    by0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new b41(by0Var, this.H0).I(2131624213, of6.M0(2131748945, null), ol.O2(G, wtb.Xc, 0, new xx3(this, (byte) 0), this.H0)).k(true);
                return false;
            } else if (i >= yg7.s1(this.a).l4.I1.f()) {
                try {
                    by0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new b41(by0Var, this.H0).I(2131623982, of6.M0(2131748721, "LimitReached"), of6.G(yg7.s1(this.a).l4.I1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q18.z0(java.lang.Integer):boolean");
    }
}
