package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class nt5 extends FrameLayout {
    public final mt5 a;
    public final lf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public nt5(Activity activity) {
        super(activity);
        mt5 mt5Var = new mt5(am.M(104.0f), am.M(111.0f), am.M(12.0f), 8);
        this.a = mt5Var;
        mt5Var.b(3.0d);
        if (!mt5Var.e) {
            invalidate();
        }
        mt5Var.e = true;
        lf0 lf0Var = new lf0(activity);
        this.b = lf0Var;
        addView(lf0Var, b1f.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(r63.g);
        this.c.setDuration(3000L);
        boolean e = ae6.e(512);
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
        this.c.setInterpolator(r63.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            mt5 mt5Var = this.a;
            if (z) {
                mt5Var.b(3.0d);
            }
            if (mt5Var.h != z) {
                mt5Var.h = z;
                ValueAnimator valueAnimator = mt5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    mt5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(mt5Var.i, 0.0f);
                    mt5Var.j = ofFloat;
                    mt5Var.k = (int) (2000.0f / am.t);
                } else {
                    mt5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(mt5Var.i, 1.0f);
                    mt5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new wc4(mt5Var, (byte) 21));
                ValueAnimator valueAnimator2 = mt5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                mt5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            mt5 mt5Var = this.a;
            mt5Var.c();
            mt5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        mt5 mt5Var = this.a;
        if (i > 0) {
            mt5Var.b(d);
        } else {
            mt5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        mt5 mt5Var = this.a;
        if (mt5Var.e != z) {
            invalidate();
        }
        mt5Var.e = z;
    }
}
