package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class u24 extends FrameLayout {
    public final boolean a;
    public final o54 b;

    public u24(o54 o54Var, Context context, boolean z) {
        super(context);
        this.b = o54Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o54 o54Var = this.b;
        b34 b34Var = o54Var.C0;
        w24 w24Var = o54Var.E0;
        a34 a34Var = o54Var.H0;
        if (!this.a && (view == w24Var || view == a34Var)) {
            canvas.save();
            float y = b34Var.getY() + b34Var.getMeasuredHeight() + 1.0f;
            if (view == w24Var) {
                y = Math.max(y, a34Var.getY() + a34Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (bm.M(16.0f) * o54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o54 o54Var = this.b;
        o54Var.L0 = true;
        o54Var.Z();
        h34 h34Var = o54Var.U0;
        if (h34Var != null) {
            h34Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o54 o54Var = this.b;
        o54Var.L0 = false;
        o54Var.Z();
        h34 h34Var = o54Var.U0;
        if (h34Var != null) {
            h34Var.a();
        }
    }
}
