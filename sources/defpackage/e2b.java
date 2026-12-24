package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class e2b extends FrameLayout implements e8c {
    public b2b[] a;
    public fi7[] b;
    public int[] c;
    public c2b d;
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
        b2b b2bVar = this.a[i];
        FrameLayout frameLayout = b2bVar.f;
        fl2 fl2Var = b2bVar.e;
        if (fl2Var.getVisibility() != 0) {
            fl2Var.setVisibility(0);
        }
        fl2Var.a(z, true);
        AnimatorSet animatorSet = b2bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            b2bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        b2bVar.h = animatorSet2;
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
        b2bVar.h.setDuration(200L);
        b2bVar.h.addListener(new j59(b2bVar, (byte) 25));
        b2bVar.h.start();
    }

    public final void c(int i, int i2, fi7 fi7Var) {
        fi7[] fi7VarArr = this.b;
        fi7VarArr[i] = fi7Var;
        this.c[i] = i2;
        b2b[] b2bVarArr = this.a;
        if (fi7Var != null) {
            b2bVarArr[i].setVisibility(0);
            b2bVarArr[i].setMessageObject(fi7Var);
            return;
        }
        b2bVarArr[i].clearAnimation();
        b2bVarArr[i].setVisibility(4);
        fi7VarArr[i] = null;
    }

    public c2b getDelegate() {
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

    public void setDelegate(c2b c2bVar) {
        this.d = c2bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        b2b[] b2bVarArr = this.a;
        for (int i3 = 0; i3 < b2bVarArr.length; i3++) {
            b2bVarArr[i3].clearAnimation();
            b2b b2bVar = b2bVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            b2bVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(l8c.v0(null, l8c.ui, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
