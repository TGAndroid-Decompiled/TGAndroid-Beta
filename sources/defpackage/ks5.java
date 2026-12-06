package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class ks5 extends FrameLayout {
    public final js5 a;
    public final gf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public ks5(Activity activity) {
        super(activity);
        js5 js5Var = new js5(ul.M(104.0f), ul.M(111.0f), ul.M(12.0f), 8);
        this.a = js5Var;
        js5Var.b(3.0d);
        if (!js5Var.e) {
            invalidate();
        }
        js5Var.e = true;
        gf0 gf0Var = new gf0(activity);
        this.b = gf0Var;
        addView(gf0Var, n0f.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(n63.g);
        this.c.setDuration(3000L);
        boolean e = wc6.e(512);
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
        this.c.setInterpolator(n63.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            js5 js5Var = this.a;
            if (z) {
                js5Var.b(3.0d);
            }
            if (js5Var.h != z) {
                js5Var.h = z;
                ValueAnimator valueAnimator = js5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    js5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(js5Var.i, 0.0f);
                    js5Var.j = ofFloat;
                    js5Var.k = (int) (2000.0f / ul.t);
                } else {
                    js5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(js5Var.i, 1.0f);
                    js5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new dc4(js5Var, (byte) 19));
                ValueAnimator valueAnimator2 = js5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                js5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            js5 js5Var = this.a;
            js5Var.c();
            js5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        js5 js5Var = this.a;
        if (i > 0) {
            js5Var.b(d);
        } else {
            js5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        js5 js5Var = this.a;
        if (js5Var.e != z) {
            invalidate();
        }
        js5Var.e = z;
    }
}
