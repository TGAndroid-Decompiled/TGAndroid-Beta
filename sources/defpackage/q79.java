package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class q79 implements lub {
    public final ProfileActivity a;

    public q79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final pub b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.i0.setRoundRadiusForExpand((int) cn.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
            t69 t69Var = profileActivity.i0;
            boolean c0 = fh2.c0(profileActivity.I2);
            if (t69Var != null && t69Var.getRootView() != null) {
                float scaleX = ((View) t69Var.getParent()).getScaleX();
                float f2 = t69Var.getImageReceiver().Q0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                nub nubVar = new nub(t69Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                t69Var.getRootView().getLocationOnScreen(iArr);
                cn.t1(t69Var, (ViewGroup) t69Var.getRootView(), fArr);
                float f3 = (t69Var.getImageReceiver().O0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (t69Var.getImageReceiver().P0 * scaleX) + iArr[1] + fArr[1];
                nubVar.c.set(f3, f4, f3 + f2, f2 + f4);
                nubVar.e = t69Var.getImageReceiver();
                nubVar.b = f;
                return nubVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void f(long j, t5a t5aVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new dj6(profileActivity, (byte) 17));
        }
        cn.h3(t5aVar, 30L);
    }
}
