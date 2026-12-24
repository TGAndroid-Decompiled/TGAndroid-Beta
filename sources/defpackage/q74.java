package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class q74 extends FrameLayout {
    public final p94 a;

    public q74(p94 p94Var, Context context) {
        super(context);
        this.a = p94Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p94 p94Var = this.a;
        v74 v74Var = p94Var.M;
        r64 r64Var = p94Var.c0;
        c84 c84Var = p94Var.T;
        if (view != c84Var && view != r64Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = v74Var.getY() + v74Var.getMeasuredHeight() + 1.0f;
        if (view == c84Var && r64Var != null) {
            y = Math.max(y, r64Var.getY() + r64Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (cn.M(16.0f) * p94Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
