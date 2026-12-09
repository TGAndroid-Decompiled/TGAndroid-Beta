package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class h24 extends FrameLayout {
    public final boolean a;
    public final a54 b;

    public h24(a54 a54Var, Context context, boolean z) {
        super(context);
        this.b = a54Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a54 a54Var = this.b;
        n24 n24Var = a54Var.C0;
        j24 j24Var = a54Var.E0;
        m24 m24Var = a54Var.H0;
        if (!this.a && (view == j24Var || view == m24Var)) {
            canvas.save();
            float y = n24Var.getY() + n24Var.getMeasuredHeight() + 1.0f;
            if (view == j24Var) {
                y = Math.max(y, m24Var.getY() + m24Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (bm.M(16.0f) * a54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a54 a54Var = this.b;
        a54Var.L0 = true;
        a54Var.Z();
        t24 t24Var = a54Var.U0;
        if (t24Var != null) {
            t24Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a54 a54Var = this.b;
        a54Var.L0 = false;
        a54Var.Z();
        t24 t24Var = a54Var.U0;
        if (t24Var != null) {
            t24Var.a();
        }
    }
}
