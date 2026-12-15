package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class ku5 extends FrameLayout {
    public final ju5 a;
    public final mf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public ku5(Activity activity) {
        super(activity);
        ju5 ju5Var = new ju5(bm.M(104.0f), bm.M(111.0f), bm.M(12.0f), 8);
        this.a = ju5Var;
        ju5Var.b(3.0d);
        if (!ju5Var.e) {
            invalidate();
        }
        ju5Var.e = true;
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        addView(mf0Var, h3f.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(f73.g);
        this.c.setDuration(3000L);
        boolean e = ye6.e(512);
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
        this.c.setInterpolator(f73.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            ju5 ju5Var = this.a;
            if (z) {
                ju5Var.b(3.0d);
            }
            if (ju5Var.h != z) {
                ju5Var.h = z;
                ValueAnimator valueAnimator = ju5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    ju5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(ju5Var.i, 0.0f);
                    ju5Var.j = ofFloat;
                    ju5Var.k = (int) (2000.0f / bm.t);
                } else {
                    ju5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(ju5Var.i, 1.0f);
                    ju5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new md4(ju5Var, (byte) 21));
                ValueAnimator valueAnimator2 = ju5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                ju5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            ju5 ju5Var = this.a;
            ju5Var.c();
            ju5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ju5 ju5Var = this.a;
        if (i > 0) {
            ju5Var.b(d);
        } else {
            ju5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        ju5 ju5Var = this.a;
        if (ju5Var.e != z) {
            invalidate();
        }
        ju5Var.e = z;
    }
}
