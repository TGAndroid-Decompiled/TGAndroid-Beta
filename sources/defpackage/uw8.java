package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class uw8 implements bjb {
    public final ProfileActivity a;

    public uw8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final fjb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) ul.T1(profileActivity.v2(), 0.0f, profileActivity.l2));
            gx8 gx8Var = profileActivity.f0;
            boolean c0 = se2.c0(profileActivity.F2);
            if (gx8Var != null && gx8Var.getRootView() != null) {
                float scaleX = ((View) gx8Var.getParent()).getScaleX();
                float f2 = gx8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                djb djbVar = new djb(gx8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                gx8Var.getRootView().getLocationOnScreen(iArr);
                ul.r1(gx8Var, (ViewGroup) gx8Var.getRootView(), fArr);
                float f3 = (gx8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (gx8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                djbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                djbVar.e = gx8Var.getImageReceiver();
                djbVar.b = f;
                return djbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, dya dyaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.X2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.n2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new ma6(profileActivity, (byte) 16));
        }
        ul.f3(dyaVar, 30L);
    }
}
