package defpackage;

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class dz8 implements lm8, ojb {
    public final ProfileActivity a;

    public dz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final TextureView M() {
        return null;
    }

    @Override
    public final sjb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.i0.setRoundRadiusForExpand((int) nm.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
            yy8 yy8Var = profileActivity.i0;
            boolean c0 = pe2.c0(profileActivity.I2);
            if (yy8Var != null && yy8Var.getRootView() != null) {
                float scaleX = ((View) yy8Var.getParent()).getScaleX();
                float f2 = yy8Var.getImageReceiver().Q0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                qjb qjbVar = new qjb(yy8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                yy8Var.getRootView().getLocationOnScreen(iArr);
                nm.t1(yy8Var, (ViewGroup) yy8Var.getRootView(), fArr);
                float f3 = (yy8Var.getImageReceiver().O0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (yy8Var.getImageReceiver().P0 * scaleX) + iArr[1] + fArr[1];
                qjbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                qjbVar.e = yy8Var.getImageReceiver();
                qjbVar.b = f;
                return qjbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void a0(xa7 xa7Var) {
        j19 j19Var = this.a.q0;
        if (j19Var != null && j19Var.a) {
            j19Var.O.f(true, 0.0f);
            j19Var.invalidate();
        }
    }

    @Override
    public final void b(long j, vx9 vx9Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new vc6(profileActivity, (byte) 17));
        }
        nm.i3(vx9Var, 30L);
    }

    @Override
    public final void i(xa7 xa7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.P0(true);
        my8 my8Var = profileActivity.R;
        if (my8Var != null && my8Var.getCurrentListView() != null) {
            profileActivity.R.getCurrentListView().P0(true);
        }
        profileActivity.g1.setBackgroundColor(ro2.f(0.1f, profileActivity.l2(profileActivity.h5.f), aje.u0(aje.U6, profileActivity.D0)));
    }
}
