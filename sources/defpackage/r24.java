package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class r24 extends FrameLayout {
    public final p54 a;

    public r24(p54 p54Var, Context context) {
        super(context);
        this.a = p54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p54 p54Var = this.a;
        u24 u24Var = p54Var.p0;
        if (view == p54Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, u24Var.getY() + u24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
