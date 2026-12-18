package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
public final class qla extends l4b {
    public int a0;
    public final wla b0;

    public qla(wla wlaVar, Context context) {
        super(context, null);
        this.b0 = wlaVar;
        this.a0 = -1;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void L() {
        this.b0.m1.invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wla wlaVar = this.b0;
        LinearLayout linearLayout = wlaVar.c2;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        yc2 yc2Var = wlaVar.e2;
        yc2Var.g0(yc2Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.a0 != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.a0;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.a0;
        if (i4 == -1) {
            this.a0 = Math.max(i4, getMeasuredHeight());
        }
    }
}
