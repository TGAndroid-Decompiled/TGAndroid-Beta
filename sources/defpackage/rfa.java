package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
public final class rfa extends oya {
    public int U;
    public final xfa V;

    public rfa(xfa xfaVar, Context context) {
        super(context, null);
        this.V = xfaVar;
        this.U = -1;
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
    public final void M() {
        this.V.j1.invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xfa xfaVar = this.V;
        LinearLayout linearLayout = xfaVar.Z1;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        ub2 ub2Var = xfaVar.b2;
        ub2Var.g0(ub2Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.U != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.U;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.U;
        if (i4 == -1) {
            this.U = Math.max(i4, getMeasuredHeight());
        }
    }
}
