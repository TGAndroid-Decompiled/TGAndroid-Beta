package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ira extends FrameLayout implements bwb {
    public fra[] a;
    public ca7[] b;
    public int[] c;
    public gra d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (am.R1()) {
            return (am.M(490.0f) - (am.M(2.0f) * (i - 1))) / i;
        }
        return (am.q.x - (am.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        fra fraVar = this.a[i];
        FrameLayout frameLayout = fraVar.f;
        mi2 mi2Var = fraVar.e;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, true);
        AnimatorSet animatorSet = fraVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            fraVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        fraVar.h = animatorSet2;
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
        fraVar.h.setDuration(200L);
        fraVar.h.addListener(new w29(fraVar, (byte) 22));
        fraVar.h.start();
    }

    public final void c(int i, int i2, ca7 ca7Var) {
        ca7[] ca7VarArr = this.b;
        ca7VarArr[i] = ca7Var;
        this.c[i] = i2;
        fra[] fraVarArr = this.a;
        if (ca7Var != null) {
            fraVarArr[i].setVisibility(0);
            fraVarArr[i].setMessageObject(ca7Var);
            return;
        }
        fraVarArr[i].clearAnimation();
        fraVarArr[i].setVisibility(4);
        ca7VarArr[i] = null;
    }

    public gra getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (am.M(2.0f) * (this.e - 1))) / this.e;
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
                M = am.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (am.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (am.R1()) {
                    layoutParams.width = am.M(490.0f) - ((am.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = am.q.x - ((am.M(2.0f) + a) * (this.e - 1));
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
            i3 = am.M(2.0f);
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

    public void setDelegate(gra graVar) {
        this.d = graVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        fra[] fraVarArr = this.a;
        for (int i3 = 0; i3 < fraVarArr.length; i3++) {
            fraVarArr[i3].clearAnimation();
            fra fraVar = fraVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            fraVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(jwb.x0(null, jwb.Ai, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
