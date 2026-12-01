package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class a18 extends jy3 {
    public final l18 A1;
    public final int z1;

    public a18(l18 l18Var, Context context, vn5 vn5Var, int i) {
        super(vn5Var, context, false, false);
        this.A1 = l18Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        ugb ugbVar = ((yfb) this.A1).u2;
        Activity activity = ugbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    ugbVar.z2 = (lm3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                ugbVar.z2 = (lm3) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void g0() {
        this.A1.Q0(this.z1);
    }

    @Override
    public final boolean y0(Integer num) {
        g18 g18Var = this.A1.H0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < g18Var.getChildCount(); i2++) {
                if (g18Var.getChildAt(i2) instanceof j89) {
                    i++;
                }
            }
            int f = fg7.s1(this.a).l4.G1.f();
            px0 px0Var = this.c;
            if (i >= f && !bgc.h(this.a).p()) {
                String G = ve6.G(fg7.s1(this.a).l4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    px0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new p31(px0Var, this.H0).I(2131624213, ve6.M0(2131748945, null), gl.O2(G, ctb.Xc, 0, new ie3(this, (byte) 29), this.H0)).k(true);
                return false;
            } else if (i >= fg7.s1(this.a).l4.H1.f()) {
                try {
                    px0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new p31(px0Var, this.H0).I(2131623982, ve6.M0(2131748724, "LimitReached"), ve6.G(fg7.s1(this.a).l4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a18.z0(java.lang.Integer):boolean");
    }
}
