package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class vr0 extends joa {
    public final ds0 v3;

    public vr0(ds0 ds0Var, Context context) {
        super(context);
        this.v3 = ds0Var;
    }

    @Override
    public final boolean H1() {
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
        ds0 ds0Var = this.v3;
        as0 as0Var = ds0Var.K;
        if (ds0Var.b) {
            mna mnaVar = ds0Var.r;
            int i4 = 0;
            for (int i5 = 0; i5 < mnaVar.getChildCount(); i5++) {
                int bottom2 = mnaVar.getChildAt(i5).getBottom() - mnaVar.getPaddingTop();
                if (bottom2 > i4) {
                    i4 = bottom2;
                }
            }
            f = ol.S1(f, i4, ds0Var.c);
        }
        if (ds0Var.w.b() <= 0) {
            i = 8;
        }
        as0Var.setVisibility(i);
        as0Var.setTranslationY(f);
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
    public final tb9 getMovingAdapter() {
        ds0 ds0Var = this.v3;
        if (ds0Var.H.E == 0 && !ds0Var.a0.H.F1) {
            return ds0Var.w;
        }
        return null;
    }

    @Override
    public final tb9 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override
    public final mna getSupportingListView() {
        return this.v3.r;
    }
}
