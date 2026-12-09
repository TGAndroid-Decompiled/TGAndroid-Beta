package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class pra extends FrameLayout implements fwb {
    public mra[] a;
    public pa7[] b;
    public int[] c;
    public nra d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (bm.R1()) {
            return (bm.M(490.0f) - (bm.M(2.0f) * (i - 1))) / i;
        }
        return (bm.q.x - (bm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        mra mraVar = this.a[i];
        FrameLayout frameLayout = mraVar.f;
        mi2 mi2Var = mraVar.e;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, true);
        AnimatorSet animatorSet = mraVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            mraVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        mraVar.h = animatorSet2;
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
        mraVar.h.setDuration(200L);
        mraVar.h.addListener(new h39(mraVar, (byte) 22));
        mraVar.h.start();
    }

    public final void c(int i, int i2, pa7 pa7Var) {
        pa7[] pa7VarArr = this.b;
        pa7VarArr[i] = pa7Var;
        this.c[i] = i2;
        mra[] mraVarArr = this.a;
        if (pa7Var != null) {
            mraVarArr[i].setVisibility(0);
            mraVarArr[i].setMessageObject(pa7Var);
            return;
        }
        mraVarArr[i].clearAnimation();
        mraVarArr[i].setVisibility(4);
        pa7VarArr[i] = null;
    }

    public nra getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (bm.M(2.0f) * (this.e - 1))) / this.e;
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
                M = bm.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (bm.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (bm.R1()) {
                    layoutParams.width = bm.M(490.0f) - ((bm.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = bm.q.x - ((bm.M(2.0f) + a) * (this.e - 1));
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
            i3 = bm.M(2.0f);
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

    public void setDelegate(nra nraVar) {
        this.d = nraVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        mra[] mraVarArr = this.a;
        for (int i3 = 0; i3 < mraVarArr.length; i3++) {
            mraVarArr[i3].clearAnimation();
            mra mraVar = mraVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            mraVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(nwb.x0(null, nwb.Ai, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
