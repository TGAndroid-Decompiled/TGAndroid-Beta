package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class uv8 implements igb {
    public final ProfileActivity a;

    public uv8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final mgb b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) gl.S1(profileActivity.l2(), 0.0f, profileActivity.l2));
            xu8 xu8Var = profileActivity.f0;
            boolean c0 = ae2.c0(profileActivity.F2);
            if (xu8Var != null && xu8Var.getRootView() != null) {
                float scaleX = ((View) xu8Var.getParent()).getScaleX();
                float f2 = xu8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                kgb kgbVar = new kgb(xu8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                xu8Var.getRootView().getLocationOnScreen(iArr);
                gl.q1(xu8Var, (ViewGroup) xu8Var.getRootView(), fArr);
                float f3 = (xu8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (xu8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                kgbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                kgbVar.e = xu8Var.getImageReceiver();
                kgbVar.b = f;
                return kgbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void c(long j, kva kvaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.M2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.c2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new b96(profileActivity, (byte) 15));
        }
        gl.e3(kvaVar, 30L);
    }
}
