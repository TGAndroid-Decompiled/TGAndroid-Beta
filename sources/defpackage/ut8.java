package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class ut8 implements jeb {
    public final ProfileActivity a;

    public ut8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final neb b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) hm.R1(profileActivity.n2(), 0.0f, profileActivity.l2));
            xs8 xs8Var = profileActivity.f0;
            boolean c0 = de2.c0(profileActivity.F2);
            if (xs8Var != null && xs8Var.getRootView() != null) {
                float scaleX = ((View) xs8Var.getParent()).getScaleX();
                float f2 = xs8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                leb lebVar = new leb(xs8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                xs8Var.getRootView().getLocationOnScreen(iArr);
                hm.p1(xs8Var, (ViewGroup) xs8Var.getRootView(), fArr);
                float f3 = (xs8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (xs8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                lebVar.c.set(f3, f4, f3 + f2, f2 + f4);
                lebVar.e = xs8Var.getImageReceiver();
                lebVar.b = f;
                return lebVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void c(long j, kta ktaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.P2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.e2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new w76(profileActivity, (byte) 16));
        }
        hm.d3(ktaVar, 30L);
    }
}
