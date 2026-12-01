package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class c14 extends FrameLayout {
    public final boolean a;
    public final w34 b;

    public c14(w34 w34Var, Context context, boolean z) {
        super(context);
        this.b = w34Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w34 w34Var = this.b;
        j14 j14Var = w34Var.C0;
        e14 e14Var = w34Var.E0;
        i14 i14Var = w34Var.H0;
        if (!this.a && (view == e14Var || view == i14Var)) {
            canvas.save();
            float y = j14Var.getY() + j14Var.getMeasuredHeight() + 1.0f;
            if (view == e14Var) {
                y = Math.max(y, i14Var.getY() + i14Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (gl.M(16.0f) * w34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w34 w34Var = this.b;
        w34Var.L0 = true;
        w34Var.Z();
        p14 p14Var = w34Var.U0;
        if (p14Var != null) {
            p14Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w34 w34Var = this.b;
        w34Var.L0 = false;
        w34Var.Z();
        p14 p14Var = w34Var.U0;
        if (p14Var != null) {
            p14Var.a();
        }
    }
}
