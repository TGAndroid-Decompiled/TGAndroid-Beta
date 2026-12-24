package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class t64 extends FrameLayout {
    public final p94 a;

    public t64(p94 p94Var, Context context) {
        super(context);
        this.a = p94Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p94 p94Var = this.a;
        w64 w64Var = p94Var.s0;
        if (view == p94Var.l0) {
            canvas.save();
            canvas.clipRect(0.0f, w64Var.getY() + w64Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
