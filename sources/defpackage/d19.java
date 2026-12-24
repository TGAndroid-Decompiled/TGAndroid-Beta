package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class d19 extends AnimatorListenerAdapter {
    public final byte a;
    public final ProfileActivity b;

    public d19(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                profileActivity.Y5 = null;
                return;
            case 4:
                profileActivity.O1 = false;
                profileActivity.a.P0 = true;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        x45 x45Var;
        a aVar;
        int u0;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                x45Var = ((e) profileActivity).glassEngine;
                x45Var.g();
                aVar = ((e) profileActivity).actionBar;
                if (profileActivity.q2) {
                    u0 = 1090519039;
                } else if (profileActivity.t6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = p0c.u0(p0c.Z7, profileActivity.A0);
                }
                aVar.J(u0, false);
                z09 z09Var = profileActivity.f0;
                ImageReceiver imageReceiver = z09Var.V;
                fn l = imageReceiver.l();
                if (l != null) {
                    l.w(z09Var);
                }
                imageReceiver.f();
                iu5 iu5Var = z09Var.a0;
                if (iu5Var != null) {
                    iu5Var.a();
                    z09Var.a0 = null;
                }
                z09Var.W = 0.0f;
                z09Var.invalidate();
                profileActivity.I0 = false;
                profileActivity.v4(false);
                return;
            case 1:
                if (profileActivity.Y5 != null && !profileActivity.b6) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    profileActivity.Z5 = animatorSet;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(profileActivity, profileActivity.q5, 1.0f));
                    profileActivity.Z5.setDuration(100L);
                    profileActivity.Z5.addListener(new t58(this, (byte) 29));
                    profileActivity.Z5.start();
                }
                profileActivity.v4(false);
                profileActivity.Y5 = null;
                return;
            case 2:
                super.onAnimationEnd(animator);
                RectF rectF = ProfileActivity.g7;
                profileActivity.b3(true);
                return;
            case 3:
                AnimatorSet animatorSet2 = profileActivity.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    profileActivity.w = null;
                    return;
                }
                return;
            case 4:
                profileActivity.O1 = false;
                profileActivity.a.P0 = true;
                profileActivity.k2.removeListener(this);
                profileActivity.d1.setBackgroundColor(-16777216);
                profileActivity.Y.setVisibility(8);
                profileActivity.o0.setVisibility(0);
                profileActivity.o0.setAlpha(1.0f);
                return;
            case 5:
                profileActivity.k2.removeListener(this);
                profileActivity.o0.setVisibility(8);
                profileActivity.o0.setAlpha(1.0f);
                return;
            default:
                profileActivity.x0 = null;
                profileActivity.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                return;
            case 4:
                RectF rectF = ProfileActivity.g7;
                ProfileActivity profileActivity = this.b;
                profileActivity.G3(false);
                profileActivity.o0.setAnimatedFileMaybe(profileActivity.f0.getImageReceiver().l());
                profileActivity.o0.L();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
