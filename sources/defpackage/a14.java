package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class a14 extends FrameLayout {
    public final a34 a;

    public a14(a34 a34Var, Context context) {
        super(context);
        this.a = a34Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a34 a34Var = this.a;
        f14 f14Var = a34Var.J;
        a04 a04Var = a34Var.W;
        n14 n14Var = a34Var.Q;
        if (view != n14Var && view != a04Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = f14Var.getY() + f14Var.getMeasuredHeight() + 1.0f;
        if (view == n14Var && a04Var != null) {
            y = Math.max(y, a04Var.getY() + a04Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (hl.M(16.0f) * a34Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
