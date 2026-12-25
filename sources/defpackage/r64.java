package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class r64 extends FrameLayout {
    public final n94 a;

    public r64(n94 n94Var, Context context) {
        super(context);
        this.a = n94Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n94 n94Var = this.a;
        u64 u64Var = n94Var.s0;
        if (view == n94Var.l0) {
            canvas.save();
            canvas.clipRect(0.0f, u64Var.getY() + u64Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
