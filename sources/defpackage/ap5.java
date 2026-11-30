package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class ap5 extends FrameLayout {
    public final zo5 a;
    public final de0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public ap5(Activity activity) {
        super(activity);
        zo5 zo5Var = new zo5(gl.M(104.0f), gl.M(111.0f), gl.M(12.0f), 8);
        this.a = zo5Var;
        zo5Var.b(3.0d);
        if (!zo5Var.e) {
            invalidate();
        }
        zo5Var.e = true;
        de0 de0Var = new de0(activity);
        this.b = de0Var;
        addView(de0Var, que.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(t43.g);
        this.c.setDuration(3000L);
        boolean e = l96.e(512);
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
        this.c.setInterpolator(t43.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            zo5 zo5Var = this.a;
            if (z) {
                zo5Var.b(3.0d);
            }
            if (zo5Var.h != z) {
                zo5Var.h = z;
                ValueAnimator valueAnimator = zo5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    zo5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(zo5Var.i, 0.0f);
                    zo5Var.j = ofFloat;
                    zo5Var.k = (int) (2000.0f / gl.t);
                } else {
                    zo5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(zo5Var.i, 1.0f);
                    zo5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new zh4(zo5Var, (byte) 12));
                ValueAnimator valueAnimator2 = zo5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                zo5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            zo5 zo5Var = this.a;
            zo5Var.c();
            zo5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        zo5 zo5Var = this.a;
        if (i > 0) {
            zo5Var.b(d);
        } else {
            zo5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        zo5 zo5Var = this.a;
        if (zo5Var.e != z) {
            invalidate();
        }
        zo5Var.e = z;
    }
}
