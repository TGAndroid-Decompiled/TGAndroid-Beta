package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class p34 extends FrameLayout {
    public final p54 a;

    public p34(p54 p54Var, Context context) {
        super(context);
        this.a = p54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p54 p54Var = this.a;
        u34 u34Var = p54Var.J;
        p24 p24Var = p54Var.W;
        c44 c44Var = p54Var.Q;
        if (view != c44Var && view != p24Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = u34Var.getY() + u34Var.getMeasuredHeight() + 1.0f;
        if (view == c44Var && p24Var != null) {
            y = Math.max(y, p24Var.getY() + p24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * p54Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
