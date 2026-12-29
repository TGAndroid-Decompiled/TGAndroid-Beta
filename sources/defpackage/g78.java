package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class g78 extends w04 {
    public final int C1;
    public final q78 D1;

    public g78(q78 q78Var, Context context, jr5 jr5Var, int i) {
        super(jr5Var, context, false, false);
        this.D1 = q78Var;
        this.C1 = i;
    }

    @Override
    public final boolean A0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g78.A0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean B0(Runnable runnable) {
        rlb rlbVar = ((wkb) this.D1).k2;
        Activity activity = rlbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    rlbVar.C2 = (l23) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                rlbVar.C2 = (l23) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void h0() {
        this.D1.L0(this.C1);
    }

    @Override
    public final boolean z0(Integer num) {
        m78 m78Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < m78Var.getChildCount(); i2++) {
                if (m78Var.getChildAt(i2) instanceof zd9) {
                    i++;
                }
            }
            int f = mk7.w1(this.a).r4.P1.f();
            uy0 uy0Var = this.c;
            if (i >= f && !t9f.h(this.a).p()) {
                String G = fj6.G(mk7.w1(this.a).r4.Q1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    uy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new v41(uy0Var, this.K0).I(2131624228, fj6.M0(2131748841, null), nm.S2(G, yle.Rc, 0, new xy3(this, (byte) 4), this.K0)).k(true);
                return false;
            } else if (i >= mk7.w1(this.a).r4.Q1.f()) {
                try {
                    uy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new v41(uy0Var, this.K0).I(2131623982, fj6.M0(2131748614, "LimitReached"), fj6.G(mk7.w1(this.a).r4.Q1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
