package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class nd8 extends d44 {
    public final int C1;
    public final xd8 D1;

    public nd8(xd8 xd8Var, Context context, fx5 fx5Var, int i) {
        super(fx5Var, context, false, false);
        this.D1 = xd8Var;
        this.C1 = i;
    }

    @Override
    public final boolean A0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd8.A0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean B0(Runnable runnable) {
        svb svbVar = ((xub) this.D1).k2;
        Activity activity = svbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    svbVar.C2 = (n53) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                svbVar.C2 = (n53) runnable;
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
        td8 td8Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < td8Var.getChildCount(); i2++) {
                if (td8Var.getChildAt(i2) instanceof nl9) {
                    i++;
                }
            }
            int f = pq7.v1(this.a).r4.M1.f();
            zz0 zz0Var = this.c;
            if (i >= f && !hwc.h(this.a).p()) {
                String G = xo6.G(pq7.v1(this.a).r4.N1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    zz0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new d61(zz0Var, this.K0).I(2131624228, xo6.M0(2131748838, null), cn.R2(G, l8c.Rc, 0, new j24(this, (byte) 3), this.K0)).k(true);
                return false;
            } else if (i >= pq7.v1(this.a).r4.N1.f()) {
                try {
                    zz0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new d61(zz0Var, this.K0).I(2131623982, xo6.M0(2131748614, "LimitReached"), xo6.G(pq7.v1(this.a).r4.N1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
