package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class id8 extends y34 {
    public final int C1;
    public final sd8 D1;

    public id8(sd8 sd8Var, Context context, ww5 ww5Var, int i) {
        super(ww5Var, context, false, false);
        this.D1 = sd8Var;
        this.C1 = i;
    }

    @Override
    public final boolean A0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id8.A0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean B0(Runnable runnable) {
        lvb lvbVar = ((qub) this.D1).k2;
        Activity activity = lvbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    lvbVar.C2 = (f53) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                lvbVar.C2 = (f53) runnable;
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
        od8 od8Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < od8Var.getChildCount(); i2++) {
                if (od8Var.getChildAt(i2) instanceof hl9) {
                    i++;
                }
            }
            int f = kq7.w1(this.a).r4.O1.f();
            uz0 uz0Var = this.c;
            if (i >= f && !mfe.h(this.a).p()) {
                String G = qo6.G(kq7.w1(this.a).r4.P1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    uz0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new x51(uz0Var, this.K0).I(2131624228, qo6.M0(2131748841, null), an.S2(G, ord.Rc, 0, new g24(this, (byte) 2), this.K0)).k(true);
                return false;
            } else if (i >= kq7.w1(this.a).r4.P1.f()) {
                try {
                    uz0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new x51(uz0Var, this.K0).I(2131623982, qo6.M0(2131748617, "LimitReached"), qo6.G(kq7.w1(this.a).r4.P1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
