package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class c04 extends FrameLayout {
    public final a34 a;

    public c04(a34 a34Var, Context context) {
        super(context);
        this.a = a34Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a34 a34Var = this.a;
        f04 f04Var = a34Var.p0;
        if (view == a34Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, f04Var.getY() + f04Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
