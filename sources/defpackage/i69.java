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
public final class i69 extends AnimatorListenerAdapter {
    public final byte a;
    public final ProfileActivity b;

    public i69(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                profileActivity.o6 = null;
                return;
            case 5:
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        b95 b95Var;
        a aVar;
        int u0;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                b95Var = ((e) profileActivity).glassEngine;
                b95Var.g();
                aVar = ((e) profileActivity).actionBar;
                if (profileActivity.t2) {
                    u0 = 1090519039;
                } else if (profileActivity.I6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = j6c.u0(j6c.Z7, profileActivity.D0);
                }
                aVar.I(u0, false);
                d69 d69Var = profileActivity.i0;
                ImageReceiver imageReceiver = d69Var.b0;
                gn l = imageReceiver.l();
                if (l != null) {
                    l.w(d69Var);
                }
                imageReceiver.f();
                sy5 sy5Var = d69Var.d0;
                if (sy5Var != null) {
                    sy5Var.a();
                    d69Var.d0 = null;
                }
                d69Var.c0 = 0.0f;
                d69Var.invalidate();
                profileActivity.L0 = false;
                profileActivity.A4(false);
                return;
            case 1:
                if (profileActivity.o6 != null && !profileActivity.r6) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    profileActivity.p6 = animatorSet;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(profileActivity, profileActivity.s5, 1.0f));
                    profileActivity.p6.setDuration(100L);
                    profileActivity.p6.addListener(new ra8(this, (byte) 29));
                    profileActivity.p6.start();
                }
                profileActivity.A4(false);
                profileActivity.o6 = null;
                return;
            case 2:
                super.onAnimationEnd(animator);
                RectF rectF = ProfileActivity.v7;
                profileActivity.g3(true);
                return;
            case 3:
                AnimatorSet animatorSet2 = profileActivity.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    profileActivity.w = null;
                    return;
                }
                return;
            case 4:
                if (profileActivity.P5 == animator) {
                    profileActivity.P5 = null;
                    return;
                }
                return;
            case 5:
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
                profileActivity.n2.removeListener(this);
                profileActivity.g1.setBackgroundColor(-16777216);
                profileActivity.b0.setVisibility(8);
                profileActivity.r0.setVisibility(0);
                profileActivity.r0.setAlpha(1.0f);
                return;
            case 6:
                profileActivity.n2.removeListener(this);
                profileActivity.r0.setVisibility(8);
                profileActivity.r0.setAlpha(1.0f);
                return;
            default:
                profileActivity.A0 = null;
                profileActivity.fragmentView.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                return;
            case 5:
                RectF rectF = ProfileActivity.v7;
                ProfileActivity profileActivity = this.b;
                profileActivity.L3(false);
                profileActivity.r0.setAnimatedFileMaybe(profileActivity.i0.getImageReceiver().l());
                profileActivity.r0.L();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
