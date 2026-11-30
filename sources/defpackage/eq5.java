package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class eq5 extends FrameLayout {
    public final dq5 a;
    public final de0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public eq5(Activity activity) {
        super(activity);
        dq5 dq5Var = new dq5(hl.M(104.0f), hl.M(111.0f), hl.M(12.0f), 8);
        this.a = dq5Var;
        dq5Var.b(3.0d);
        if (!dq5Var.e) {
            invalidate();
        }
        dq5Var.e = true;
        de0 de0Var = new de0(activity);
        this.b = de0Var;
        addView(de0Var, rwe.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(v43.g);
        this.c.setDuration(3000L);
        boolean e = oa6.e(512);
        this.f = e;
        if (e) {
            this.c.start();
        }
        setClipChildren(false);
    }

    public final void a() {
        if (this.d) {
            return;
        }
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.d = true;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(v43.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            dq5 dq5Var = this.a;
            if (z) {
                dq5Var.b(3.0d);
            }
            if (dq5Var.h != z) {
                dq5Var.h = z;
                ValueAnimator valueAnimator = dq5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    dq5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(dq5Var.i, 0.0f);
                    dq5Var.j = ofFloat;
                    dq5Var.k = (int) (2000.0f / hl.t);
                } else {
                    dq5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(dq5Var.i, 1.0f);
                    dq5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new gi4(dq5Var, (byte) 12));
                ValueAnimator valueAnimator2 = dq5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                dq5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            dq5 dq5Var = this.a;
            dq5Var.c();
            dq5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        dq5 dq5Var = this.a;
        if (i > 0) {
            dq5Var.b(d);
        } else {
            dq5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        dq5 dq5Var = this.a;
        if (dq5Var.e != z) {
            invalidate();
        }
        dq5Var.e = z;
    }
}
