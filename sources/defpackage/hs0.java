package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class hs0 extends hsa {
    public final ps0 w3;

    public hs0(ps0 ps0Var, Context context) {
        super(context);
        this.w3 = ps0Var;
    }

    @Override
    public final boolean H1() {
        return this.w3.b;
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
        ps0 ps0Var = this.w3;
        ms0 ms0Var = ps0Var.K;
        if (ps0Var.b) {
            kra kraVar = ps0Var.r;
            int i4 = 0;
            for (int i5 = 0; i5 < kraVar.getChildCount(); i5++) {
                int bottom2 = kraVar.getChildAt(i5).getBottom() - kraVar.getPaddingTop();
                if (bottom2 > i4) {
                    i4 = bottom2;
                }
            }
            f = bm.U1(f, i4, ps0Var.c);
        }
        if (ps0Var.w.b() <= 0) {
            i = 8;
        }
        ms0Var.setVisibility(i);
        ms0Var.setTranslationY(f);
    }

    @Override
    public final int getAnimateToColumnsCount() {
        return this.w3.e;
    }

    @Override
    public final float getChangeColumnsProgress() {
        return this.w3.c;
    }

    @Override
    public final int getColumnsCount() {
        return this.w3.d;
    }

    @Override
    public final mf9 getMovingAdapter() {
        ps0 ps0Var = this.w3;
        if (ps0Var.H.E == 0 && !ps0Var.a0.H.F1) {
            return ps0Var.w;
        }
        return null;
    }

    @Override
    public final mf9 getSupportingAdapter() {
        return this.w3.x;
    }

    @Override
    public final kra getSupportingListView() {
        return this.w3.r;
    }
}
