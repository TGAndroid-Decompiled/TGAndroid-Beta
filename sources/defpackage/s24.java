package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class s24 extends FrameLayout {
    public final boolean a;
    public final m54 b;

    public s24(m54 m54Var, Context context, boolean z) {
        super(context);
        this.b = m54Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m54 m54Var = this.b;
        z24 z24Var = m54Var.C0;
        u24 u24Var = m54Var.E0;
        y24 y24Var = m54Var.H0;
        if (!this.a && (view == u24Var || view == y24Var)) {
            canvas.save();
            float y = z24Var.getY() + z24Var.getMeasuredHeight() + 1.0f;
            if (view == u24Var) {
                y = Math.max(y, y24Var.getY() + y24Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (bm.M(16.0f) * m54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m54 m54Var = this.b;
        m54Var.L0 = true;
        m54Var.Z();
        f34 f34Var = m54Var.U0;
        if (f34Var != null) {
            f34Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m54 m54Var = this.b;
        m54Var.L0 = false;
        m54Var.Z();
        f34 f34Var = m54Var.U0;
        if (f34Var != null) {
            f34Var.a();
        }
    }
}
