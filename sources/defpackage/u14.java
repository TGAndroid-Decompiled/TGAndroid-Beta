package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class u14 extends FrameLayout {
    public final s44 a;

    public u14(s44 s44Var, Context context) {
        super(context);
        this.a = s44Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s44 s44Var = this.a;
        x14 x14Var = s44Var.p0;
        if (view == s44Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, x14Var.getY() + x14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
