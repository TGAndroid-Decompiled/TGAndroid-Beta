package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class nc8 extends b44 {
    public final int C1;
    public final xc8 D1;

    public nc8(xc8 xc8Var, Context context, bx5 bx5Var, int i) {
        super(bx5Var, context, false, false);
        this.D1 = xc8Var;
        this.C1 = i;
    }

    @Override
    public final boolean A0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc8.A0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean B0(Runnable runnable) {
        uub uubVar = ((ytb) this.D1).k2;
        Activity activity = uubVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    uubVar.C2 = (l53) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                uubVar.C2 = (l53) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void g0() {
        this.D1.L0(this.C1);
    }

    @Override
    public final boolean z0(Integer num) {
        tc8 tc8Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < tc8Var.getChildCount(); i2++) {
                if (tc8Var.getChildAt(i2) instanceof nk9) {
                    i++;
                }
            }
            int f = cq7.w1(this.a).r4.M1.f();
            yz0 yz0Var = this.c;
            if (i >= f && !yuc.h(this.a).p()) {
                String G = uo6.G(cq7.w1(this.a).r4.N1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    yz0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new b61(yz0Var, this.K0).I(2131624228, uo6.M0(2131748841, null), cn.R2(G, d7c.Rc, 0, new b24(this, (byte) 4), this.K0)).k(true);
                return false;
            } else if (i >= cq7.w1(this.a).r4.N1.f()) {
                try {
                    yz0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new b61(yz0Var, this.K0).I(2131623982, uo6.M0(2131748617, "LimitReached"), uo6.G(cq7.w1(this.a).r4.N1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
