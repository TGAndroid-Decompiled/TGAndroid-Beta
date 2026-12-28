package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class qu5 extends FrameLayout {
    public final pu5 a;
    public final cg0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public qu5(Activity activity) {
        super(activity);
        pu5 pu5Var = new pu5(nm.M(104.0f), nm.M(111.0f), nm.M(12.0f), 8);
        this.a = pu5Var;
        pu5Var.b(3.0d);
        if (!pu5Var.e) {
            invalidate();
        }
        pu5Var.e = true;
        cg0 cg0Var = new cg0(activity);
        this.b = cg0Var;
        addView(cg0Var, nqh.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(h63.g);
        this.c.setDuration(3000L);
        boolean e = crh.e(512);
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
        this.c.setInterpolator(h63.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            pu5 pu5Var = this.a;
            if (z) {
                pu5Var.b(3.0d);
            }
            if (pu5Var.h != z) {
                pu5Var.h = z;
                ValueAnimator valueAnimator = pu5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    pu5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(pu5Var.i, 0.0f);
                    pu5Var.j = ofFloat;
                    pu5Var.k = (int) (2000.0f / nm.t);
                } else {
                    pu5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(pu5Var.i, 1.0f);
                    pu5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new nd4(pu5Var, (byte) 24));
                ValueAnimator valueAnimator2 = pu5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                pu5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            pu5 pu5Var = this.a;
            pu5Var.c();
            pu5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        pu5 pu5Var = this.a;
        if (i > 0) {
            pu5Var.b(d);
        } else {
            pu5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        pu5 pu5Var = this.a;
        if (pu5Var.e != z) {
            invalidate();
        }
        pu5Var.e = z;
    }
}
