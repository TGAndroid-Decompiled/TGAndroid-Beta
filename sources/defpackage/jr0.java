package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class jr0 extends sna {
    public final rr0 v3;

    public jr0(rr0 rr0Var, Context context) {
        super(context);
        this.v3 = rr0Var;
    }

    @Override
    public final boolean G1() {
        return this.v3.b;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            int bottom = getChildAt(i3).getBottom() - getPaddingTop();
            if (bottom > i2) {
                i2 = bottom;
            }
        }
        float f = i2;
        rr0 rr0Var = this.v3;
        or0 or0Var = rr0Var.K;
        if (rr0Var.b) {
            vma vmaVar = rr0Var.r;
            int i4 = 0;
            for (int i5 = 0; i5 < vmaVar.getChildCount(); i5++) {
                int bottom2 = vmaVar.getChildAt(i5).getBottom() - vmaVar.getPaddingTop();
                if (bottom2 > i4) {
                    i4 = bottom2;
                }
            }
            f = gl.S1(f, i4, rr0Var.c);
        }
        if (rr0Var.w.b() <= 0) {
            i = 8;
        }
        or0Var.setVisibility(i);
        or0Var.setTranslationY(f);
    }

    @Override
    public final int getAnimateToColumnsCount() {
        return this.v3.e;
    }

    @Override
    public final float getChangeColumnsProgress() {
        return this.v3.c;
    }

    @Override
    public final int getColumnsCount() {
        return this.v3.d;
    }

    @Override
    public final ya9 getMovingAdapter() {
        rr0 rr0Var = this.v3;
        if (rr0Var.H.E == 0 && !rr0Var.a0.H.F1) {
            return rr0Var.w;
        }
        return null;
    }

    @Override
    public final ya9 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override
    public final vma getSupportingListView() {
        return this.v3.r;
    }
}
