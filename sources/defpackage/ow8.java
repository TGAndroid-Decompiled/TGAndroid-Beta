package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class ow8 implements ehb {
    public final ProfileActivity a;

    public ow8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final ihb b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) ol.S1(profileActivity.m2(), 0.0f, profileActivity.l2));
            qv8 qv8Var = profileActivity.f0;
            boolean c0 = ne2.c0(profileActivity.F2);
            if (qv8Var != null && qv8Var.getRootView() != null) {
                float scaleX = ((View) qv8Var.getParent()).getScaleX();
                float f2 = qv8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                ghb ghbVar = new ghb(qv8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                qv8Var.getRootView().getLocationOnScreen(iArr);
                ol.q1(qv8Var, (ViewGroup) qv8Var.getRootView(), fArr);
                float f3 = (qv8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (qv8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                ghbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                ghbVar.e = qv8Var.getImageReceiver();
                ghbVar.b = f;
                return ghbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void c(long j, gwa gwaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.N2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.d2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new v96(profileActivity, (byte) 15));
        }
        ol.e3(gwaVar, 30L);
    }
}
