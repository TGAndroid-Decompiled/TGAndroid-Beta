package defpackage;

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class tv8 implements jj8, feb {
    public final ProfileActivity a;

    public tv8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final TextureView V() {
        return null;
    }

    @Override
    public final jeb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.i0.setRoundRadiusForExpand((int) pm.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
            ov8 ov8Var = profileActivity.i0;
            boolean c0 = gd2.c0(profileActivity.I2);
            if (ov8Var != null && ov8Var.getRootView() != null) {
                float scaleX = ((View) ov8Var.getParent()).getScaleX();
                float f2 = ov8Var.getImageReceiver().Q0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                heb hebVar = new heb(ov8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                ov8Var.getRootView().getLocationOnScreen(iArr);
                pm.t1(ov8Var, (ViewGroup) ov8Var.getRootView(), fArr);
                float f3 = (ov8Var.getImageReceiver().O0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (ov8Var.getImageReceiver().P0 * scaleX) + iArr[1] + fArr[1];
                hebVar.c.set(f3, f4, f3 + f2, f2 + f4);
                hebVar.e = ov8Var.getImageReceiver();
                hebVar.b = f;
                return hebVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, ys9 ys9Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new l96(profileActivity, (byte) 17));
        }
        pm.i3(ys9Var, 30L);
    }

    @Override
    public final void h0(z77 z77Var) {
        wx8 wx8Var = this.a.q0;
        if (wx8Var != null && wx8Var.a) {
            wx8Var.O.f(true, 0.0f);
            wx8Var.invalidate();
        }
    }

    @Override
    public final void p(z77 z77Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.P0(true);
        dv8 dv8Var = profileActivity.R;
        if (dv8Var != null && dv8Var.getCurrentListView() != null) {
            profileActivity.R.getCurrentListView().P0(true);
        }
        profileActivity.g1.setBackgroundColor(en2.f(0.1f, profileActivity.l2(profileActivity.h5.f), ave.u0(ave.U6, profileActivity.D0)));
    }
}
