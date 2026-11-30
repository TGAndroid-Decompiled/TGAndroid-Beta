package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class dna extends FrameLayout implements qrb {
    public zma[] a;
    public a77[] b;
    public int[] c;
    public ana d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (hl.P1()) {
            return (hl.M(490.0f) - (hl.M(2.0f) * (i - 1))) / i;
        }
        return (hl.q.x - (hl.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        zma zmaVar = this.a[i];
        FrameLayout frameLayout = zmaVar.f;
        yg2 yg2Var = zmaVar.e;
        if (yg2Var.getVisibility() != 0) {
            yg2Var.setVisibility(0);
        }
        yg2Var.a(z, true);
        AnimatorSet animatorSet = zmaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            zmaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        zmaVar.h = animatorSet2;
        float f2 = 0.81f;
        if (z) {
            f = 0.81f;
        } else {
            f = 1.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(frameLayout, View.SCALE_X, f);
        if (!z) {
            f2 = 1.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(frameLayout, View.SCALE_Y, f2));
        zmaVar.h.setDuration(200L);
        zmaVar.h.addListener(new gs9(zmaVar, (byte) 14));
        zmaVar.h.start();
    }

    public final void c(int i, int i2, a77 a77Var) {
        a77[] a77VarArr = this.b;
        a77VarArr[i] = a77Var;
        this.c[i] = i2;
        zma[] zmaVarArr = this.a;
        if (a77Var != null) {
            zmaVarArr[i].setVisibility(0);
            zmaVarArr[i].setMessageObject(a77Var);
            return;
        }
        zmaVarArr[i].clearAnimation();
        zmaVarArr[i].setVisibility(4);
        a77VarArr[i] = null;
    }

    public ana getDelegate() {
        return this.d;
    }

    @Override
    public final void invalidate() {
        for (int i = 0; i < 6; i++) {
            this.a[i].invalidate();
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int a;
        int M;
        View[] viewArr = this.a;
        if (this.r) {
            a = (View.MeasureSpec.getSize(i) - (hl.M(2.0f) * (this.e - 1))) / this.e;
        } else {
            a = a(this.e);
        }
        this.h = true;
        int i3 = 0;
        for (int i4 = 0; i4 < this.e; i4++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i4].getLayoutParams();
            if (this.f) {
                M = 0;
            } else {
                M = hl.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (hl.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (hl.P1()) {
                    layoutParams.width = hl.M(490.0f) - ((hl.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = hl.q.x - ((hl.M(2.0f) + a) * (this.e - 1));
                }
            } else {
                layoutParams.width = a;
            }
            layoutParams.height = a;
            layoutParams.gravity = 51;
            viewArr[i4].setLayoutParams(layoutParams);
        }
        this.h = false;
        if (!this.f) {
            i3 = hl.M(2.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + a, 1073741824));
    }

    @Override
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(ana anaVar) {
        this.d = anaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        zma[] zmaVarArr = this.a;
        for (int i3 = 0; i3 < zmaVarArr.length; i3++) {
            zmaVarArr[i3].clearAnimation();
            zma zmaVar = zmaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            zmaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(xrb.w0(null, xrb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
