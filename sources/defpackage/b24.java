package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class b24 extends FrameLayout {
    public final y44 a;

    public b24(y44 y44Var, Context context) {
        super(context);
        this.a = y44Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y44 y44Var = this.a;
        e24 e24Var = y44Var.p0;
        if (view == y44Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, e24Var.getY() + e24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
