package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class o06 extends FrameLayout {
    public final n06 a;
    public final yg0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public o06(Activity activity) {
        super(activity);
        n06 n06Var = new n06(cn.M(104.0f), cn.M(111.0f), cn.M(12.0f), 8);
        this.a = n06Var;
        n06Var.b(3.0d);
        if (!n06Var.e) {
            invalidate();
        }
        n06Var.e = true;
        yg0 yg0Var = new yg0(activity);
        this.b = yg0Var;
        addView(yg0Var, mgf.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(m93.g);
        this.c.setDuration(3000L);
        boolean e = ol6.e(512);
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
        this.c.setInterpolator(m93.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            n06 n06Var = this.a;
            if (z) {
                n06Var.b(3.0d);
            }
            if (n06Var.h != z) {
                n06Var.h = z;
                ValueAnimator valueAnimator = n06Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    n06Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(n06Var.i, 0.0f);
                    n06Var.j = ofFloat;
                    n06Var.k = (int) (2000.0f / cn.t);
                } else {
                    n06Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(n06Var.i, 1.0f);
                    n06Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new nh4(n06Var, (byte) 23));
                ValueAnimator valueAnimator2 = n06Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                n06Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            n06 n06Var = this.a;
            n06Var.c();
            n06Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        n06 n06Var = this.a;
        if (i > 0) {
            n06Var.b(d);
        } else {
            n06Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        n06 n06Var = this.a;
        if (n06Var.e != z) {
            invalidate();
        }
        n06Var.e = z;
    }
}
