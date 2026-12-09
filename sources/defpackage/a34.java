package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class a34 extends FrameLayout {
    public final a54 a;

    public a34(a54 a54Var, Context context) {
        super(context);
        this.a = a54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a54 a54Var = this.a;
        f34 f34Var = a54Var.J;
        b24 b24Var = a54Var.W;
        n34 n34Var = a54Var.Q;
        if (view != n34Var && view != b24Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = f34Var.getY() + f34Var.getMeasuredHeight() + 1.0f;
        if (view == n34Var && b24Var != null) {
            y = Math.max(y, b24Var.getY() + b24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * a54Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
