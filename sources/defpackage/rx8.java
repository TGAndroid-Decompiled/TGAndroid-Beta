package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class rx8 implements sjb {
    public final ProfileActivity a;

    public rx8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final wjb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) am.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
            dy8 dy8Var = profileActivity.f0;
            boolean c0 = ve2.c0(profileActivity.F2);
            if (dy8Var != null && dy8Var.getRootView() != null) {
                float scaleX = ((View) dy8Var.getParent()).getScaleX();
                float f2 = dy8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                ujb ujbVar = new ujb(dy8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                dy8Var.getRootView().getLocationOnScreen(iArr);
                am.s1(dy8Var, (ViewGroup) dy8Var.getRootView(), fArr);
                float f3 = (dy8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (dy8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                ujbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                ujbVar.e = dy8Var.getImageReceiver();
                ujbVar.b = f;
                return ujbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, tya tyaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new rb6(profileActivity, (byte) 16));
        }
        am.g3(tyaVar, 30L);
    }
}
