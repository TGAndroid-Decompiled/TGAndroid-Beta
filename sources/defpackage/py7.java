package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class py7 extends ix3 {
    public final int D1;
    public final az7 E1;

    public py7(az7 az7Var, Context context, tl5 tl5Var, int i) {
        super(tl5Var, context, false, false);
        this.E1 = az7Var;
        this.D1 = i;
    }

    @Override
    public final boolean E0(Integer num) {
        vy7 vy7Var = this.E1.B0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < vy7Var.getChildCount(); i2++) {
                if (vy7Var.getChildAt(i2) instanceof a69) {
                    i++;
                }
            }
            int f = ce7.s1(this.a).l4.F1.f();
            ex0 ex0Var = this.c;
            if (i >= f && !pdc.h(this.a).p()) {
                String G = sc6.G(ce7.s1(this.a).l4.G1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    ex0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new e31(ex0Var, this.J0).I(2131624213, sc6.M0(2131748945, null), gl.O2(G, pqb.Xc, 0, new ih3(this, (byte) 28), this.J0)).k(true);
                return false;
            } else if (i >= ce7.s1(this.a).l4.G1.f()) {
                try {
                    ex0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new e31(ex0Var, this.J0).I(2131623982, sc6.M0(2131748724, "LimitReached"), sc6.G(ce7.s1(this.a).l4.G1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean F0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py7.F0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean G0(Runnable runnable) {
        jeb jebVar = ((ndb) this.E1).o2;
        Activity activity = jebVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    jebVar.z2 = (rl3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                jebVar.z2 = (rl3) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void k0() {
        this.E1.Q0(this.D1);
    }
}
