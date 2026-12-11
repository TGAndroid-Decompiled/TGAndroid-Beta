package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class a48 extends kz3 {
    public final m48 A1;
    public final int z1;

    public a48(m48 m48Var, Context context, gq5 gq5Var, int i) {
        super(gq5Var, context, false, false);
        this.A1 = m48Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        bkb bkbVar = ((fjb) this.A1).e2;
        Activity activity = bkbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    bkbVar.z2 = (t23) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                bkbVar.z2 = (t23) runnable;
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
        g48 g48Var = this.A1.r0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < g48Var.getChildCount(); i2++) {
                if (g48Var.getChildAt(i2) instanceof qb9) {
                    i++;
                }
            }
            int f = li7.s1(this.a).n4.H1.f();
            my0 my0Var = this.c;
            if (i >= f && !djc.h(this.a).p()) {
                String G = jh6.G(li7.s1(this.a).n4.I1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(2131624214, jh6.M0(2131748929, null), am.Q2(G, jwb.Xc, 0, new fy3(this, (byte) 0), this.H0)).k(true);
                return false;
            } else if (i >= li7.s1(this.a).n4.I1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(2131623982, jh6.M0(2131748705, "LimitReached"), jh6.G(li7.s1(this.a).n4.I1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a48.z0(java.lang.Integer):boolean");
    }
}
