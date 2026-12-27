package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class n64 extends FrameLayout {
    public final j94 a;

    public n64(j94 j94Var, Context context) {
        super(context);
        this.a = j94Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j94 j94Var = this.a;
        q64 q64Var = j94Var.s0;
        if (view == j94Var.l0) {
            canvas.save();
            canvas.clipRect(0.0f, q64Var.getY() + q64Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
