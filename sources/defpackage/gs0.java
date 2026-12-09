package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class gs0 extends ara {
    public final os0 w3;

    public gs0(os0 os0Var, Context context) {
        super(context);
        this.w3 = os0Var;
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
        os0 os0Var = this.w3;
        ls0 ls0Var = os0Var.K;
        if (os0Var.b) {
            dqa dqaVar = os0Var.r;
            int i4 = 0;
            for (int i5 = 0; i5 < dqaVar.getChildCount(); i5++) {
                int bottom2 = dqaVar.getChildAt(i5).getBottom() - dqaVar.getPaddingTop();
                if (bottom2 > i4) {
                    i4 = bottom2;
                }
            }
            f = bm.U1(f, i4, os0Var.c);
        }
        if (os0Var.w.b() <= 0) {
            i = 8;
        }
        ls0Var.setVisibility(i);
        ls0Var.setTranslationY(f);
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
    public final pe9 getMovingAdapter() {
        os0 os0Var = this.w3;
        if (os0Var.H.E == 0 && !os0Var.a0.H.F1) {
            return os0Var.w;
        }
        return null;
    }

    @Override
    public final pe9 getSupportingAdapter() {
        return this.w3.x;
    }

    @Override
    public final dqa getSupportingListView() {
        return this.w3.r;
    }
}
