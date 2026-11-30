package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class uu8 implements hfb {
    public final ProfileActivity a;

    public uu8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final lfb b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) hl.S1(profileActivity.l2(), 0.0f, profileActivity.l2));
            wt8 wt8Var = profileActivity.f0;
            boolean c0 = gd2.c0(profileActivity.F2);
            if (wt8Var != null && wt8Var.getRootView() != null) {
                float scaleX = ((View) wt8Var.getParent()).getScaleX();
                float f2 = wt8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                jfb jfbVar = new jfb(wt8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                wt8Var.getRootView().getLocationOnScreen(iArr);
                hl.q1(wt8Var, (ViewGroup) wt8Var.getRootView(), fArr);
                float f3 = (wt8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (wt8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                jfbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                jfbVar.e = wt8Var.getImageReceiver();
                jfbVar.b = f;
                return jfbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void c(long j, jua juaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.M2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.c2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new f86(profileActivity, (byte) 15));
        }
        hl.e3(juaVar, 30L);
    }
}
