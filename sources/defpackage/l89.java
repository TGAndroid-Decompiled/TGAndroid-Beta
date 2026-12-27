package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class l89 implements dvb {
    public final ProfileActivity a;

    public l89(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final hvb b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.i0.setRoundRadiusForExpand((int) an.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
            n79 n79Var = profileActivity.i0;
            boolean c0 = yg2.c0(profileActivity.I2);
            if (n79Var != null && n79Var.getRootView() != null) {
                float scaleX = ((View) n79Var.getParent()).getScaleX();
                float f2 = n79Var.getImageReceiver().Q0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                fvb fvbVar = new fvb(n79Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                n79Var.getRootView().getLocationOnScreen(iArr);
                an.t1(n79Var, (ViewGroup) n79Var.getRootView(), fArr);
                float f3 = (n79Var.getImageReceiver().O0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (n79Var.getImageReceiver().P0 * scaleX) + iArr[1] + fArr[1];
                fvbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                fvbVar.e = n79Var.getImageReceiver();
                fvbVar.b = f;
                return fvbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void i(long j, l6a l6aVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new zi6(profileActivity, (byte) 17));
        }
        an.i3(l6aVar, 30L);
    }
}
