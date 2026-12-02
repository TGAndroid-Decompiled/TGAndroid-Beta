package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class vr5 extends FrameLayout {
    public final ur5 a;
    public final af0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public vr5(Activity activity) {
        super(activity);
        ur5 ur5Var = new ur5(ol.M(104.0f), ol.M(111.0f), ol.M(12.0f), 8);
        this.a = ur5Var;
        ur5Var.b(3.0d);
        if (!ur5Var.e) {
            invalidate();
        }
        ur5Var.e = true;
        af0 af0Var = new af0(activity);
        this.b = af0Var;
        addView(af0Var, tye.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(j63.g);
        this.c.setDuration(3000L);
        boolean e = gc6.e(512);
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
            ur5 ur5Var = this.a;
            if (z) {
                ur5Var.b(3.0d);
            }
            if (ur5Var.h != z) {
                ur5Var.h = z;
                ValueAnimator valueAnimator = ur5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    ur5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(ur5Var.i, 0.0f);
                    ur5Var.j = ofFloat;
                    ur5Var.k = (int) (2000.0f / ol.t);
                } else {
                    ur5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(ur5Var.i, 1.0f);
                    ur5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new yh4(ur5Var, (byte) 15));
                ValueAnimator valueAnimator2 = ur5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                ur5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            ur5 ur5Var = this.a;
            ur5Var.c();
            ur5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ur5 ur5Var = this.a;
        if (i > 0) {
            ur5Var.b(d);
        } else {
            ur5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        ur5 ur5Var = this.a;
        if (ur5Var.e != z) {
            invalidate();
        }
        ur5Var.e = z;
    }
}
