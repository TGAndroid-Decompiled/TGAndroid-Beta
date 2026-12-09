package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class d24 extends FrameLayout {
    public final a54 a;

    public d24(a54 a54Var, Context context) {
        super(context);
        this.a = a54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a54 a54Var = this.a;
        g24 g24Var = a54Var.p0;
        if (view == a54Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, g24Var.getY() + g24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
