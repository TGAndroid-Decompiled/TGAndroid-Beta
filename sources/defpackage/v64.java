package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class v64 extends FrameLayout {
    public final boolean a;
    public final n94 b;

    public v64(n94 n94Var, Context context, boolean z) {
        super(context);
        this.b = n94Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n94 n94Var = this.b;
        b74 b74Var = n94Var.F0;
        x64 x64Var = n94Var.H0;
        a74 a74Var = n94Var.K0;
        if (!this.a && (view == x64Var || view == a74Var)) {
            canvas.save();
            float y = b74Var.getY() + b74Var.getMeasuredHeight() + 1.0f;
            if (view == x64Var) {
                y = Math.max(y, a74Var.getY() + a74Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (cn.M(16.0f) * n94Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n94 n94Var = this.b;
        n94Var.O0 = true;
        n94Var.Y();
        h74 h74Var = n94Var.X0;
        if (h74Var != null) {
            h74Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n94 n94Var = this.b;
        n94Var.O0 = false;
        n94Var.Y();
        h74 h74Var = n94Var.X0;
        if (h74Var != null) {
            h74Var.a();
        }
    }
}
