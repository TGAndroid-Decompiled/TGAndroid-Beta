package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class q0b extends FrameLayout implements c6c {
    public n0b[] a;
    public ug7[] b;
    public int[] c;
    public o0b d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (cm.R1()) {
            return (cm.M(490.0f) - (cm.M(2.0f) * (i - 1))) / i;
        }
        return (cm.q.x - (cm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        n0b n0bVar = this.a[i];
        FrameLayout frameLayout = n0bVar.f;
        ck2 ck2Var = n0bVar.e;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, true);
        AnimatorSet animatorSet = n0bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            n0bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        n0bVar.h = animatorSet2;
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
        n0bVar.h.setDuration(200L);
        n0bVar.h.addListener(new t79(n0bVar, (byte) 23));
        n0bVar.h.start();
    }

    public final void c(int i, int i2, ug7 ug7Var) {
        ug7[] ug7VarArr = this.b;
        ug7VarArr[i] = ug7Var;
        this.c[i] = i2;
        n0b[] n0bVarArr = this.a;
        if (ug7Var != null) {
            n0bVarArr[i].setVisibility(0);
            n0bVarArr[i].setMessageObject(ug7Var);
            return;
        }
        n0bVarArr[i].clearAnimation();
        n0bVarArr[i].setVisibility(4);
        ug7VarArr[i] = null;
    }

    public o0b getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (cm.M(2.0f) * (this.e - 1))) / this.e;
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
                M = cm.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (cm.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (cm.R1()) {
                    layoutParams.width = cm.M(490.0f) - ((cm.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = cm.q.x - ((cm.M(2.0f) + a) * (this.e - 1));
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
            i3 = cm.M(2.0f);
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

    public void setDelegate(o0b o0bVar) {
        this.d = o0bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        n0b[] n0bVarArr = this.a;
        for (int i3 = 0; i3 < n0bVarArr.length; i3++) {
            n0bVarArr[i3].clearAnimation();
            n0b n0bVar = n0bVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            n0bVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(j6c.v0(null, j6c.ui, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
