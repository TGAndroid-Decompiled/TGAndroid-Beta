package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class az7 extends fy3 {
    public final int D1;
    public final mz7 E1;

    public az7(mz7 mz7Var, Context context, om5 om5Var, int i) {
        super(om5Var, context, false, false);
        this.E1 = mz7Var;
        this.D1 = i;
    }

    @Override
    public final boolean E0(Integer num) {
        hz7 hz7Var = this.E1.H0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < hz7Var.getChildCount(); i2++) {
                if (hz7Var.getChildAt(i2) instanceof i69) {
                    i++;
                }
            }
            int f = ye7.t1(this.a).m4.F1.f();
            dy0 dy0Var = this.c;
            if (i >= f && !aec.h(this.a).p()) {
                String G = nd6.G(ye7.t1(this.a).m4.G1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    dy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new d41(dy0Var, this.J0).I(2131624211, nd6.M0(2131748921, null), hm.N2(G, brb.Xc, 0, new zw3(this, (byte) 0), this.J0)).k(true);
                return false;
            } else if (i >= ye7.t1(this.a).m4.G1.f()) {
                try {
                    dy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new d41(dy0Var, this.J0).I(2131623982, nd6.M0(2131748700, "LimitReached"), nd6.G(ye7.t1(this.a).m4.G1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean F0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az7.F0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean G0(Runnable runnable) {
        seb sebVar = ((wdb) this.E1).u2;
        Activity activity = sebVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    sebVar.z2 = (om3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                sebVar.z2 = (om3) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void l0() {
        this.E1.Q0(this.D1);
    }
}
