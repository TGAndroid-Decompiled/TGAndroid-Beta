package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class ry8 implements elb {
    public final ProfileActivity a;

    public ry8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final ilb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
            dz8 dz8Var = profileActivity.f0;
            boolean c0 = bf2.c0(profileActivity.F2);
            if (dz8Var != null && dz8Var.getRootView() != null) {
                float scaleX = ((View) dz8Var.getParent()).getScaleX();
                float f2 = dz8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                glb glbVar = new glb(dz8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                dz8Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(dz8Var, (ViewGroup) dz8Var.getRootView(), fArr);
                float f3 = (dz8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (dz8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                glbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                glbVar.e = dz8Var.getImageReceiver();
                glbVar.b = f;
                return glbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, d0b d0bVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new nc6(profileActivity, (byte) 16));
        }
        bm.g3(d0bVar, 30L);
    }
}
