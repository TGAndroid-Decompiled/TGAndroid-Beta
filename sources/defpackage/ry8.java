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
public final class ry8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ProfileActivity b;

    public ry8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                profileActivity.l6 = null;
                return;
            case 5:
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
        y35 y35Var;
        a aVar;
        int w0;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                y35Var = ((e) profileActivity).glassEngine;
                y35Var.g();
                aVar = ((e) profileActivity).actionBar;
                if (profileActivity.q2) {
                    w0 = 1090519039;
                } else if (profileActivity.F6 != null) {
                    w0 = 553648127;
                } else {
                    w0 = nwb.w0(nwb.f8, profileActivity.A0);
                }
                aVar.K(w0, false);
                my8 my8Var = profileActivity.f0;
                ImageReceiver imageReceiver = my8Var.V;
                fn m = imageReceiver.m();
                if (m != null) {
                    m.w(my8Var);
                }
                imageReceiver.f();
                zs5 zs5Var = my8Var.a0;
                if (zs5Var != null) {
                    zs5Var.a();
                    my8Var.a0 = null;
                }
                my8Var.W = 0.0f;
                my8Var.invalidate();
                profileActivity.I0 = false;
                profileActivity.s4(false);
                return;
            case 1:
                if (profileActivity.l6 != null && !profileActivity.o6) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    profileActivity.m6 = animatorSet;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(profileActivity, profileActivity.p5, 1.0f));
                    profileActivity.m6.setDuration(100L);
                    profileActivity.m6.addListener(new v48(this, (byte) 28));
                    profileActivity.m6.start();
                }
                profileActivity.s4(false);
                profileActivity.l6 = null;
                return;
            case 2:
                super.onAnimationEnd(animator);
                RectF rectF = ProfileActivity.s7;
                profileActivity.Y2(true);
                return;
            case 3:
                AnimatorSet animatorSet2 = profileActivity.w;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    profileActivity.w = null;
                    return;
                }
                return;
            case 4:
                if (profileActivity.M5 == animator) {
                    profileActivity.M5 = null;
                    return;
                }
                return;
            case 5:
                profileActivity.O1 = false;
                profileActivity.a.P0 = true;
                profileActivity.k2.removeListener(this);
                profileActivity.d1.setBackgroundColor(-16777216);
                profileActivity.Y.setVisibility(8);
                profileActivity.o0.setVisibility(0);
                profileActivity.o0.setAlpha(1.0f);
                return;
            case 6:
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
            case 5:
                RectF rectF = ProfileActivity.s7;
                ProfileActivity profileActivity = this.b;
                profileActivity.D3(false);
                profileActivity.o0.setAnimatedFileMaybe(profileActivity.f0.getImageReceiver().m());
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
