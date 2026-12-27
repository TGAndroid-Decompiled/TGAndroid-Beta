package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class r64 extends FrameLayout {
    public final boolean a;
    public final j94 b;

    public r64(j94 j94Var, Context context, boolean z) {
        super(context);
        this.b = j94Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j94 j94Var = this.b;
        x64 x64Var = j94Var.F0;
        t64 t64Var = j94Var.H0;
        w64 w64Var = j94Var.K0;
        if (!this.a && (view == t64Var || view == w64Var)) {
            canvas.save();
            float y = x64Var.getY() + x64Var.getMeasuredHeight() + 1.0f;
            if (view == t64Var) {
                y = Math.max(y, w64Var.getY() + w64Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (an.M(16.0f) * j94Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j94 j94Var = this.b;
        j94Var.O0 = true;
        j94Var.Y();
        d74 d74Var = j94Var.X0;
        if (d74Var != null) {
            d74Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j94 j94Var = this.b;
        j94Var.O0 = false;
        j94Var.Y();
        d74 d74Var = j94Var.X0;
        if (d74Var != null) {
            d74Var.a();
        }
    }
}
