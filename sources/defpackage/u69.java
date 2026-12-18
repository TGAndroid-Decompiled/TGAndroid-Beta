package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class u69 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ProfileActivity c;

    public u69(ProfileActivity profileActivity, boolean z, byte b) {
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
        bn5 bn5Var;
        byte b = this.a;
        boolean z = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.v7;
                profileActivity.y4(z);
                profileActivity.b0.setClickable(true);
                if (z) {
                    g3b g3bVar = profileActivity.X0;
                    if (g3bVar.J.getWidth() != 0 && !g3bVar.e.isFocused()) {
                        g3bVar.e.requestFocus();
                        cm.H3(g3bVar.e);
                    }
                }
                profileActivity.g3(true);
                profileActivity.Z1 = null;
                profileActivity.fragmentView.invalidate();
                if (z) {
                    profileActivity.b5 = true;
                    profileActivity.B3();
                    Activity parentActivity = profileActivity.getParentActivity();
                    i = ((e) profileActivity).classGuid;
                    cm.Y2(parentActivity, i);
                    profileActivity.S.setPreventMoving(false);
                    return;
                }
                return;
            default:
                if (profileActivity.j0 != null && (bn5Var = profileActivity.k0) != null) {
                    if (!z) {
                        bn5Var.setVisibility(4);
                    }
                    profileActivity.j0 = null;
                    return;
                }
                return;
        }
    }
}
