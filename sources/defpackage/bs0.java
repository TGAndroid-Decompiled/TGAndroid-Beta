package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class bs0 extends eqa {
    public final js0 w3;

    public bs0(js0 js0Var, Context context) {
        super(context);
        this.w3 = js0Var;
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
        js0 js0Var = this.w3;
        gs0 gs0Var = js0Var.K;
        if (js0Var.b) {
            ipa ipaVar = js0Var.r;
            int i4 = 0;
            for (int i5 = 0; i5 < ipaVar.getChildCount(); i5++) {
                int bottom2 = ipaVar.getChildAt(i5).getBottom() - ipaVar.getPaddingTop();
                if (bottom2 > i4) {
                    i4 = bottom2;
                }
            }
            f = ul.T1(f, i4, js0Var.c);
        }
        if (js0Var.w.b() <= 0) {
            i = 8;
        }
        gs0Var.setVisibility(i);
        gs0Var.setTranslationY(f);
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
    public final kd9 getMovingAdapter() {
        js0 js0Var = this.w3;
        if (js0Var.H.E == 0 && !js0Var.a0.H.F1) {
            return js0Var.w;
        }
        return null;
    }

    @Override
    public final kd9 getSupportingAdapter() {
        return this.w3.x;
    }

    @Override
    public final ipa getSupportingListView() {
        return this.w3.r;
    }
}
