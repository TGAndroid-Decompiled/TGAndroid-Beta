package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class ay8 implements xjb {
    public final ProfileActivity a;

    public ay8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final bkb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.v2(), 0.0f, profileActivity.l2));
            my8 my8Var = profileActivity.f0;
            boolean c0 = we2.c0(profileActivity.F2);
            if (my8Var != null && my8Var.getRootView() != null) {
                float scaleX = ((View) my8Var.getParent()).getScaleX();
                float f2 = my8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                zjb zjbVar = new zjb(my8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                my8Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(my8Var, (ViewGroup) my8Var.getRootView(), fArr);
                float f3 = (my8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (my8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                zjbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                zjbVar.e = my8Var.getImageReceiver();
                zjbVar.b = f;
                return zjbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, zya zyaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.X2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.n2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new sb6(profileActivity, (byte) 16));
        }
        bm.g3(zyaVar, 30L);
    }
}
