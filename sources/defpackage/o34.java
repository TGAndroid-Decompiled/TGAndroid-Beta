package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class o34 extends FrameLayout {
    public final o54 a;

    public o34(o54 o54Var, Context context) {
        super(context);
        this.a = o54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o54 o54Var = this.a;
        t34 t34Var = o54Var.J;
        o24 o24Var = o54Var.W;
        b44 b44Var = o54Var.Q;
        if (view != b44Var && view != o24Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = t34Var.getY() + t34Var.getMeasuredHeight() + 1.0f;
        if (view == b44Var && o24Var != null) {
            y = Math.max(y, o24Var.getY() + o24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * o54Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
