package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class o34 extends FrameLayout {
    public final n54 a;

    public o34(n54 n54Var, Context context) {
        super(context);
        this.a = n54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n54 n54Var = this.a;
        t34 t34Var = n54Var.J;
        o24 o24Var = n54Var.W;
        a44 a44Var = n54Var.Q;
        if (view != a44Var && view != o24Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = t34Var.getY() + t34Var.getMeasuredHeight() + 1.0f;
        if (view == a44Var && o24Var != null) {
            y = Math.max(y, o24Var.getY() + o24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * n54Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
