package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class ds5 extends FrameLayout {
    public final cs5 a;
    public final bf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public ds5(Activity activity) {
        super(activity);
        cs5 cs5Var = new cs5(pl.M(104.0f), pl.M(111.0f), pl.M(12.0f), 8);
        this.a = cs5Var;
        cs5Var.b(3.0d);
        if (!cs5Var.e) {
            invalidate();
        }
        cs5Var.e = true;
        bf0 bf0Var = new bf0(activity);
        this.b = bf0Var;
        addView(bf0Var, j0f.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(j63.g);
        this.c.setDuration(3000L);
        boolean e = rc6.e(512);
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
            cs5 cs5Var = this.a;
            if (z) {
                cs5Var.b(3.0d);
            }
            if (cs5Var.h != z) {
                cs5Var.h = z;
                ValueAnimator valueAnimator = cs5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    cs5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(cs5Var.i, 0.0f);
                    cs5Var.j = ofFloat;
                    cs5Var.k = (int) (2000.0f / pl.t);
                } else {
                    cs5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(cs5Var.i, 1.0f);
                    cs5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new zb4(cs5Var, (byte) 19));
                ValueAnimator valueAnimator2 = cs5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                cs5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            cs5 cs5Var = this.a;
            cs5Var.c();
            cs5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        cs5 cs5Var = this.a;
        if (i > 0) {
            cs5Var.b(d);
        } else {
            cs5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        cs5 cs5Var = this.a;
        if (cs5Var.e != z) {
            invalidate();
        }
        cs5Var.e = z;
    }
}
