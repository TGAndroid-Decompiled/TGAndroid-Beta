package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class f24 extends FrameLayout {
    public final boolean a;
    public final y44 b;

    public f24(y44 y44Var, Context context, boolean z) {
        super(context);
        this.b = y44Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y44 y44Var = this.b;
        l24 l24Var = y44Var.C0;
        h24 h24Var = y44Var.E0;
        k24 k24Var = y44Var.H0;
        if (!this.a && (view == h24Var || view == k24Var)) {
            canvas.save();
            float y = l24Var.getY() + l24Var.getMeasuredHeight() + 1.0f;
            if (view == h24Var) {
                y = Math.max(y, k24Var.getY() + k24Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (am.M(16.0f) * y44Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y44 y44Var = this.b;
        y44Var.L0 = true;
        y44Var.Z();
        r24 r24Var = y44Var.U0;
        if (r24Var != null) {
            r24Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y44 y44Var = this.b;
        y44Var.L0 = false;
        y44Var.Z();
        r24 r24Var = y44Var.U0;
        if (r24Var != null) {
            r24Var.a();
        }
    }
}
