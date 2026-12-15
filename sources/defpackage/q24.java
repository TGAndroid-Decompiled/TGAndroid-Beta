package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class q24 extends FrameLayout {
    public final o54 a;

    public q24(o54 o54Var, Context context) {
        super(context);
        this.a = o54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o54 o54Var = this.a;
        t24 t24Var = o54Var.p0;
        if (view == o54Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, t24Var.getY() + t24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
