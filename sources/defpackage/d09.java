package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class d09 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ProfileActivity c;

    public d09(ProfileActivity profileActivity, boolean z, byte b) {
        this.a = b;
        this.c = profileActivity;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.g0 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        ii5 ii5Var;
        byte b = this.a;
        boolean z = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.s7;
                profileActivity.r4(z);
                profileActivity.Y.setClickable(true);
                if (z) {
                    lva lvaVar = profileActivity.U0;
                    if (lvaVar.G.getWidth() != 0 && !lvaVar.e.isFocused()) {
                        lvaVar.e.requestFocus();
                        bm.H3(lvaVar.e);
                    }
                }
                profileActivity.Z2(true);
                profileActivity.W1 = null;
                profileActivity.fragmentView.invalidate();
                if (z) {
                    profileActivity.Y4 = true;
                    profileActivity.u3();
                    Activity parentActivity = profileActivity.getParentActivity();
                    i = ((e) profileActivity).classGuid;
                    bm.Y2(parentActivity, i);
                    profileActivity.P.setPreventMoving(false);
                    return;
                }
                return;
            default:
                if (profileActivity.g0 != null && (ii5Var = profileActivity.h0) != null) {
                    if (!z) {
                        ii5Var.setVisibility(4);
                    }
                    profileActivity.g0 = null;
                    return;
                }
                return;
        }
    }
}
