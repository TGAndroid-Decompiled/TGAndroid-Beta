package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class e1b extends FrameLayout implements w6c {
    public b1b[] a;
    public qh7[] b;
    public int[] c;
    public c1b d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (cn.S1()) {
            return (cn.M(490.0f) - (cn.M(2.0f) * (i - 1))) / i;
        }
        return (cn.q.x - (cn.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        b1b b1bVar = this.a[i];
        FrameLayout frameLayout = b1bVar.f;
        dl2 dl2Var = b1bVar.e;
        if (dl2Var.getVisibility() != 0) {
            dl2Var.setVisibility(0);
        }
        dl2Var.a(z, true);
        AnimatorSet animatorSet = b1bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            b1bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        b1bVar.h = animatorSet2;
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
        b1bVar.h.setDuration(200L);
        b1bVar.h.addListener(new k49(b1bVar, (byte) 25));
        b1bVar.h.start();
    }

    public final void c(int i, int i2, qh7 qh7Var) {
        qh7[] qh7VarArr = this.b;
        qh7VarArr[i] = qh7Var;
        this.c[i] = i2;
        b1b[] b1bVarArr = this.a;
        if (qh7Var != null) {
            b1bVarArr[i].setVisibility(0);
            b1bVarArr[i].setMessageObject(qh7Var);
            return;
        }
        b1bVarArr[i].clearAnimation();
        b1bVarArr[i].setVisibility(4);
        qh7VarArr[i] = null;
    }

    public c1b getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (cn.M(2.0f) * (this.e - 1))) / this.e;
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
                M = cn.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (cn.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (cn.S1()) {
                    layoutParams.width = cn.M(490.0f) - ((cn.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = cn.q.x - ((cn.M(2.0f) + a) * (this.e - 1));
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
            i3 = cn.M(2.0f);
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

    public void setDelegate(c1b c1bVar) {
        this.d = c1bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        b1b[] b1bVarArr = this.a;
        for (int i3 = 0; i3 < b1bVarArr.length; i3++) {
            b1bVarArr[i3].clearAnimation();
            b1b b1bVar = b1bVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            b1bVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(d7c.v0(null, d7c.ui, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
