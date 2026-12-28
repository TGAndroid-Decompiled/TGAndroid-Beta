package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class o58 extends v04 {
    public final int C1;
    public final y58 D1;

    public o58(y58 y58Var, Context context, hr5 hr5Var, int i) {
        super(hr5Var, context, false, false);
        this.D1 = y58Var;
        this.C1 = i;
    }

    @Override
    public final boolean A0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o58.A0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean B0(Runnable runnable) {
        xjb xjbVar = ((bjb) this.D1).k2;
        Activity activity = xjbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    xjbVar.C2 = (k23) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                xjbVar.C2 = (k23) runnable;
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
        u58 u58Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < u58Var.getChildCount(); i2++) {
                if (u58Var.getChildAt(i2) instanceof hc9) {
                    i++;
                }
            }
            int f = gj7.w1(this.a).r4.N1.f();
            uy0 uy0Var = this.c;
            if (i >= f && !b6f.h(this.a).p()) {
                String G = ki6.G(gj7.w1(this.a).r4.O1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    uy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new u41(uy0Var, this.K0).I(2131624228, ki6.M0(2131748841, null), nm.S2(G, aje.Rc, 0, new wy3(this, (byte) 4), this.K0)).k(true);
                return false;
            } else if (i >= gj7.w1(this.a).r4.O1.f()) {
                try {
                    uy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new u41(uy0Var, this.K0).I(2131623982, ki6.M0(2131748617, "LimitReached"), ki6.G(gj7.w1(this.a).r4.O1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
