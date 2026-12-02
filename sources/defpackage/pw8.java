package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class pw8 implements fhb {
    public final ProfileActivity a;

    public pw8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final jhb b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) ol.S1(profileActivity.m2(), 0.0f, profileActivity.l2));
            rv8 rv8Var = profileActivity.f0;
            boolean c0 = ne2.c0(profileActivity.F2);
            if (rv8Var != null && rv8Var.getRootView() != null) {
                float scaleX = ((View) rv8Var.getParent()).getScaleX();
                float f2 = rv8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                hhb hhbVar = new hhb(rv8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                rv8Var.getRootView().getLocationOnScreen(iArr);
                ol.q1(rv8Var, (ViewGroup) rv8Var.getRootView(), fArr);
                float f3 = (rv8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (rv8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                hhbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                hhbVar.e = rv8Var.getImageReceiver();
                hhbVar.b = f;
                return hhbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void c(long j, hwa hwaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.N2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.d2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new w96(profileActivity, (byte) 15));
        }
        ol.e3(hwaVar, 30L);
    }
}
