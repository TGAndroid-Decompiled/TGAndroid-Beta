package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class ot5 extends FrameLayout {
    public final nt5 a;
    public final lf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public ot5(Activity activity) {
        super(activity);
        nt5 nt5Var = new nt5(bm.M(104.0f), bm.M(111.0f), bm.M(12.0f), 8);
        this.a = nt5Var;
        nt5Var.b(3.0d);
        if (!nt5Var.e) {
            invalidate();
        }
        nt5Var.e = true;
        lf0 lf0Var = new lf0(activity);
        this.b = lf0Var;
        addView(lf0Var, k1f.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(t63.g);
        this.c.setDuration(3000L);
        boolean e = be6.e(512);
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
        this.c.setInterpolator(t63.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            nt5 nt5Var = this.a;
            if (z) {
                nt5Var.b(3.0d);
            }
            if (nt5Var.h != z) {
                nt5Var.h = z;
                ValueAnimator valueAnimator = nt5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    nt5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(nt5Var.i, 0.0f);
                    nt5Var.j = ofFloat;
                    nt5Var.k = (int) (2000.0f / bm.t);
                } else {
                    nt5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(nt5Var.i, 1.0f);
                    nt5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new gc4(nt5Var, (byte) 23));
                ValueAnimator valueAnimator2 = nt5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                nt5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            nt5 nt5Var = this.a;
            nt5Var.c();
            nt5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        nt5 nt5Var = this.a;
        if (i > 0) {
            nt5Var.b(d);
        } else {
            nt5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        nt5 nt5Var = this.a;
        if (nt5Var.e != z) {
            invalidate();
        }
        nt5Var.e = z;
    }
}
