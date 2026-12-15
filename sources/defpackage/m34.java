package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class m34 extends FrameLayout {
    public final m54 a;

    public m34(m54 m54Var, Context context) {
        super(context);
        this.a = m54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m54 m54Var = this.a;
        r34 r34Var = m54Var.J;
        m24 m24Var = m54Var.W;
        z34 z34Var = m54Var.Q;
        if (view != z34Var && view != m24Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = r34Var.getY() + r34Var.getMeasuredHeight() + 1.0f;
        if (view == z34Var && m24Var != null) {
            y = Math.max(y, m24Var.getY() + m24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * m54Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
