package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class v04 extends FrameLayout {
    public final t34 a;

    public v04(t34 t34Var, Context context) {
        super(context);
        this.a = t34Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t34 t34Var = this.a;
        y04 y04Var = t34Var.p0;
        if (view == t34Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, y04Var.getY() + y04Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
