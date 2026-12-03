package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class ur5 extends FrameLayout {
    public final tr5 a;
    public final af0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public ur5(Activity activity) {
        super(activity);
        tr5 tr5Var = new tr5(ol.M(104.0f), ol.M(111.0f), ol.M(12.0f), 8);
        this.a = tr5Var;
        tr5Var.b(3.0d);
        if (!tr5Var.e) {
            invalidate();
        }
        tr5Var.e = true;
        af0 af0Var = new af0(activity);
        this.b = af0Var;
        addView(af0Var, sye.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(j63.g);
        this.c.setDuration(3000L);
        boolean e = fc6.e(512);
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
        this.c.setInterpolator(j63.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            tr5 tr5Var = this.a;
            if (z) {
                tr5Var.b(3.0d);
            }
            if (tr5Var.h != z) {
                tr5Var.h = z;
                ValueAnimator valueAnimator = tr5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    tr5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(tr5Var.i, 0.0f);
                    tr5Var.j = ofFloat;
                    tr5Var.k = (int) (2000.0f / ol.t);
                } else {
                    tr5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(tr5Var.i, 1.0f);
                    tr5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new xh4(tr5Var, (byte) 15));
                ValueAnimator valueAnimator2 = tr5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                tr5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            tr5 tr5Var = this.a;
            tr5Var.c();
            tr5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        tr5 tr5Var = this.a;
        if (i > 0) {
            tr5Var.b(d);
        } else {
            tr5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        tr5 tr5Var = this.a;
        if (tr5Var.e != z) {
            invalidate();
        }
        tr5Var.e = z;
    }
}
