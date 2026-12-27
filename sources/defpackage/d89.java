package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class d89 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ProfileActivity c;

    public d89(ProfileActivity profileActivity, boolean z, byte b) {
        this.a = b;
        this.c = profileActivity;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.j0 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        zn5 zn5Var;
        byte b = this.a;
        boolean z = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                profileActivity.D4(z);
                profileActivity.b0.setClickable(true);
                if (z) {
                    u4b u4bVar = profileActivity.X0;
                    if (u4bVar.J.getWidth() != 0 && !u4bVar.e.isFocused()) {
                        u4bVar.e.requestFocus();
                        an.J3(u4bVar.e);
                    }
                }
                profileActivity.k3(true);
                profileActivity.Z1 = null;
                profileActivity.fragmentView.invalidate();
                if (z) {
                    profileActivity.g5 = true;
                    profileActivity.G3();
                    Activity parentActivity = profileActivity.getParentActivity();
                    i = ((e) profileActivity).classGuid;
                    an.a3(parentActivity, i);
                    profileActivity.S.setPreventMoving(false);
                    return;
                }
                return;
            default:
                if (profileActivity.j0 != null && (zn5Var = profileActivity.k0) != null) {
                    if (!z) {
                        zn5Var.setVisibility(4);
                    }
                    profileActivity.j0 = null;
                    return;
                }
                return;
        }
    }
}
