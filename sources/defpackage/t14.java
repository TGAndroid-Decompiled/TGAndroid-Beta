package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class t14 extends FrameLayout {
    public final r44 a;

    public t14(r44 r44Var, Context context) {
        super(context);
        this.a = r44Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r44 r44Var = this.a;
        w14 w14Var = r44Var.p0;
        if (view == r44Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, w14Var.getY() + w14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
