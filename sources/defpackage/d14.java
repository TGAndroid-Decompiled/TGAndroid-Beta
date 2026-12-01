package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class d14 extends FrameLayout {
    public final boolean a;
    public final x34 b;

    public d14(x34 x34Var, Context context, boolean z) {
        super(context);
        this.b = x34Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x34 x34Var = this.b;
        k14 k14Var = x34Var.C0;
        f14 f14Var = x34Var.E0;
        j14 j14Var = x34Var.H0;
        if (!this.a && (view == f14Var || view == j14Var)) {
            canvas.save();
            float y = k14Var.getY() + k14Var.getMeasuredHeight() + 1.0f;
            if (view == f14Var) {
                y = Math.max(y, j14Var.getY() + j14Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (gl.M(16.0f) * x34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x34 x34Var = this.b;
        x34Var.L0 = true;
        x34Var.Z();
        q14 q14Var = x34Var.U0;
        if (q14Var != null) {
            q14Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x34 x34Var = this.b;
        x34Var.L0 = false;
        x34Var.Z();
        q14 q14Var = x34Var.U0;
        if (q14Var != null) {
            q14Var.a();
        }
    }
}
