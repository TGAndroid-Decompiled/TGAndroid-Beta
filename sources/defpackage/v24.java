package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class v24 extends FrameLayout {
    public final boolean a;
    public final p54 b;

    public v24(p54 p54Var, Context context, boolean z) {
        super(context);
        this.b = p54Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p54 p54Var = this.b;
        c34 c34Var = p54Var.C0;
        x24 x24Var = p54Var.E0;
        b34 b34Var = p54Var.H0;
        if (!this.a && (view == x24Var || view == b34Var)) {
            canvas.save();
            float y = c34Var.getY() + c34Var.getMeasuredHeight() + 1.0f;
            if (view == x24Var) {
                y = Math.max(y, b34Var.getY() + b34Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (bm.M(16.0f) * p54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p54 p54Var = this.b;
        p54Var.L0 = true;
        p54Var.Z();
        i34 i34Var = p54Var.U0;
        if (i34Var != null) {
            i34Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p54 p54Var = this.b;
        p54Var.L0 = false;
        p54Var.Z();
        i34 i34Var = p54Var.U0;
        if (i34Var != null) {
            i34Var.a();
        }
    }
}
