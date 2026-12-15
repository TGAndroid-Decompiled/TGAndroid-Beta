package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class lu5 extends FrameLayout {
    public final ku5 a;
    public final mf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public lu5(Activity activity) {
        super(activity);
        ku5 ku5Var = new ku5(bm.M(104.0f), bm.M(111.0f), bm.M(12.0f), 8);
        this.a = ku5Var;
        ku5Var.b(3.0d);
        if (!ku5Var.e) {
            invalidate();
        }
        ku5Var.e = true;
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        addView(mf0Var, j3f.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(f73.g);
        this.c.setDuration(3000L);
        boolean e = ze6.e(512);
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
            ku5 ku5Var = this.a;
            if (z) {
                ku5Var.b(3.0d);
            }
            if (ku5Var.h != z) {
                ku5Var.h = z;
                ValueAnimator valueAnimator = ku5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    ku5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(ku5Var.i, 0.0f);
                    ku5Var.j = ofFloat;
                    ku5Var.k = (int) (2000.0f / bm.t);
                } else {
                    ku5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(ku5Var.i, 1.0f);
                    ku5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new nd4(ku5Var, (byte) 21));
                ValueAnimator valueAnimator2 = ku5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                ku5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            ku5 ku5Var = this.a;
            ku5Var.c();
            ku5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ku5 ku5Var = this.a;
        if (i > 0) {
            ku5Var.b(d);
        } else {
            ku5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        ku5 ku5Var = this.a;
        if (ku5Var.e != z) {
            invalidate();
        }
        ku5Var.e = z;
    }
}
