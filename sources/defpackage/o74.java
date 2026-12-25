package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class o74 extends FrameLayout {
    public final n94 a;

    public o74(n94 n94Var, Context context) {
        super(context);
        this.a = n94Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n94 n94Var = this.a;
        t74 t74Var = n94Var.M;
        p64 p64Var = n94Var.c0;
        a84 a84Var = n94Var.T;
        if (view != a84Var && view != p64Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = t74Var.getY() + t74Var.getMeasuredHeight() + 1.0f;
        if (view == a84Var && p64Var != null) {
            y = Math.max(y, p64Var.getY() + p64Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (cn.M(16.0f) * n94Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
