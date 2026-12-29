package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class rsa extends FrameLayout implements rle {
    public osa[] a;
    public dc7[] b;
    public int[] c;
    public psa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (nm.S1()) {
            return (nm.M(490.0f) - (nm.M(2.0f) * (i - 1))) / i;
        }
        return (nm.q.x - (nm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        osa osaVar = this.a[i];
        FrameLayout frameLayout = osaVar.f;
        ki2 ki2Var = osaVar.e;
        if (ki2Var.getVisibility() != 0) {
            ki2Var.setVisibility(0);
        }
        ki2Var.a(z, true);
        AnimatorSet animatorSet = osaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            osaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        osaVar.h = animatorSet2;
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
        osaVar.h.setDuration(200L);
        osaVar.h.addListener(new by8(osaVar, (byte) 27));
        osaVar.h.start();
    }

    public final void c(int i, int i2, dc7 dc7Var) {
        dc7[] dc7VarArr = this.b;
        dc7VarArr[i] = dc7Var;
        this.c[i] = i2;
        osa[] osaVarArr = this.a;
        if (dc7Var != null) {
            osaVarArr[i].setVisibility(0);
            osaVarArr[i].setMessageObject(dc7Var);
            return;
        }
        osaVarArr[i].clearAnimation();
        osaVarArr[i].setVisibility(4);
        dc7VarArr[i] = null;
    }

    public psa getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (nm.M(2.0f) * (this.e - 1))) / this.e;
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
                M = nm.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (nm.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (nm.S1()) {
                    layoutParams.width = nm.M(490.0f) - ((nm.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = nm.q.x - ((nm.M(2.0f) + a) * (this.e - 1));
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
            i3 = nm.M(2.0f);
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

    public void setDelegate(psa psaVar) {
        this.d = psaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        osa[] osaVarArr = this.a;
        for (int i3 = 0; i3 < osaVarArr.length; i3++) {
            osaVarArr[i3].clearAnimation();
            osa osaVar = osaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            osaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(yle.v0(null, yle.ui, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
