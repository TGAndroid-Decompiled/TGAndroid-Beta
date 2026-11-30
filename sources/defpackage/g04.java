package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class g04 extends FrameLayout {
    public final boolean a;
    public final a34 b;

    public g04(a34 a34Var, Context context, boolean z) {
        super(context);
        this.b = a34Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a34 a34Var = this.b;
        n04 n04Var = a34Var.C0;
        i04 i04Var = a34Var.E0;
        m04 m04Var = a34Var.H0;
        if (!this.a && (view == i04Var || view == m04Var)) {
            canvas.save();
            float y = n04Var.getY() + n04Var.getMeasuredHeight() + 1.0f;
            if (view == i04Var) {
                y = Math.max(y, m04Var.getY() + m04Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (hl.M(16.0f) * a34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a34 a34Var = this.b;
        a34Var.L0 = true;
        a34Var.Z();
        t04 t04Var = a34Var.U0;
        if (t04Var != null) {
            t04Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a34 a34Var = this.b;
        a34Var.L0 = false;
        a34Var.Z();
        t04 t04Var = a34Var.U0;
        if (t04Var != null) {
            t04Var.a();
        }
    }
}
