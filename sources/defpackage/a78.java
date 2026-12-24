package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class a78 extends b04 {
    public final l78 A1;
    public final int z1;

    public a78(l78 l78Var, Context context, rr5 rr5Var, int i) {
        super(rr5Var, context, false, false);
        this.A1 = l78Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a78.A0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean B0(Runnable runnable) {
        xnb xnbVar = ((bnb) this.A1).h2;
        Activity activity = xnbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    xnbVar.z2 = (d33) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                xnbVar.z2 = (d33) runnable;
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
    public final boolean z0(Integer num) {
        h78 h78Var = this.A1.s0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < h78Var.getChildCount(); i2++) {
                if (h78Var.getChildAt(i2) instanceof te9) {
                    i++;
                }
            }
            int f = pk7.u1(this.a).n4.M1.f();
            iy0 iy0Var = this.c;
            if (i >= f && !znc.h(this.a).p()) {
                String G = wi6.G(pk7.u1(this.a).n4.N1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    iy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new j41(iy0Var, this.H0).I(2131624215, wi6.M0(2131748871, null), bm.R2(G, p0c.Rc, 0, new uf3(this, (byte) 28), this.H0)).k(true);
                return false;
            } else if (i >= pk7.u1(this.a).n4.N1.f()) {
                try {
                    iy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new j41(iy0Var, this.H0).I(2131623982, wi6.M0(2131748647, "LimitReached"), wi6.G(pk7.u1(this.a).n4.N1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
