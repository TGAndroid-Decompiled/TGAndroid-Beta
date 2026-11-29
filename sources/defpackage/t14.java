package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class t14 extends FrameLayout {
    public final t34 a;

    public t14(t34 t34Var, Context context) {
        super(context);
        this.a = t34Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t34 t34Var = this.a;
        y14 y14Var = t34Var.J;
        t04 t04Var = t34Var.W;
        g24 g24Var = t34Var.Q;
        if (view != g24Var && view != t04Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = y14Var.getY() + y14Var.getMeasuredHeight() + 1.0f;
        if (view == g24Var && t04Var != null) {
            y = Math.max(y, t04Var.getY() + t04Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (hm.L(16.0f) * t34Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
