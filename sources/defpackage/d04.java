package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class d04 extends FrameLayout {
    public final boolean a;
    public final x24 b;

    public d04(x24 x24Var, Context context, boolean z) {
        super(context);
        this.b = x24Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x24 x24Var = this.b;
        k04 k04Var = x24Var.C0;
        f04 f04Var = x24Var.E0;
        j04 j04Var = x24Var.H0;
        if (!this.a && (view == f04Var || view == j04Var)) {
            canvas.save();
            float y = k04Var.getY() + k04Var.getMeasuredHeight() + 1.0f;
            if (view == f04Var) {
                y = Math.max(y, j04Var.getY() + j04Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (gl.M(16.0f) * x24Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x24 x24Var = this.b;
        x24Var.L0 = true;
        x24Var.Y();
        q04 q04Var = x24Var.U0;
        if (q04Var != null) {
            q04Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x24 x24Var = this.b;
        x24Var.L0 = false;
        x24Var.Y();
        q04 q04Var = x24Var.U0;
        if (q04Var != null) {
            q04Var.a();
        }
    }
}
