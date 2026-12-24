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
public final class u79 extends AnimatorListenerAdapter {
    public final byte a;
    public final ProfileActivity b;

    public u79(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                profileActivity.g6 = null;
                return;
            case 4:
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
        ka5 ka5Var;
        a aVar;
        int u0;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                ka5Var = ((e) profileActivity).glassEngine;
                ka5Var.g();
                aVar = ((e) profileActivity).actionBar;
                if (profileActivity.t2) {
                    u0 = 1090519039;
                } else if (profileActivity.B6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = l8c.u0(l8c.Z7, profileActivity.D0);
                }
                aVar.K(u0, false);
                q79 q79Var = profileActivity.i0;
                ImageReceiver imageReceiver = q79Var.b0;
                ho l = imageReceiver.l();
                if (l != null) {
                    l.w(q79Var);
                }
                imageReceiver.f();
                zz5 zz5Var = q79Var.d0;
                if (zz5Var != null) {
                    zz5Var.a();
                    q79Var.d0 = null;
                }
                q79Var.c0 = 0.0f;
                q79Var.invalidate();
                profileActivity.L0 = false;
                profileActivity.F4(false);
                return;
            case 1:
                if (profileActivity.g6 != null && !profileActivity.j6) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    profileActivity.h6 = animatorSet;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(profileActivity, profileActivity.y5, 1.0f));
                    profileActivity.h6.setDuration(100L);
                    profileActivity.h6.addListener(new j59(this, (byte) 1));
                    profileActivity.h6.start();
                }
                profileActivity.F4(false);
                profileActivity.g6 = null;
                return;
            case 2:
                super.onAnimationEnd(animator);
                RectF rectF = ProfileActivity.o7;
                profileActivity.k3(true);
                return;
            case 3:
                AnimatorSet animatorSet2 = profileActivity.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    profileActivity.w = null;
                    return;
                }
                return;
            case 4:
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
                profileActivity.n2.removeListener(this);
                profileActivity.g1.setBackgroundColor(-16777216);
                profileActivity.b0.setVisibility(8);
                profileActivity.r0.setVisibility(0);
                profileActivity.r0.setAlpha(1.0f);
                return;
            case 5:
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
            case 4:
                RectF rectF = ProfileActivity.o7;
                ProfileActivity profileActivity = this.b;
                profileActivity.Q3(false);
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
