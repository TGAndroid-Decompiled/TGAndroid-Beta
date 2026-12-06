package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class c24 extends FrameLayout {
    public final boolean a;
    public final w44 b;

    public c24(w44 w44Var, Context context, boolean z) {
        super(context);
        this.b = w44Var;
        this.a = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w44 w44Var = this.b;
        j24 j24Var = w44Var.C0;
        e24 e24Var = w44Var.E0;
        i24 i24Var = w44Var.H0;
        if (!this.a && (view == e24Var || view == i24Var)) {
            canvas.save();
            float y = j24Var.getY() + j24Var.getMeasuredHeight() + 1.0f;
            if (view == e24Var) {
                y = Math.max(y, i24Var.getY() + i24Var.getMeasuredHeight() + 1.0f);
            }
            canvas.clipRect(0.0f, y - (ul.M(16.0f) * w44Var.a.e), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w44 w44Var = this.b;
        w44Var.L0 = true;
        w44Var.Z();
        p24 p24Var = w44Var.U0;
        if (p24Var != null) {
            p24Var.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w44 w44Var = this.b;
        w44Var.L0 = false;
        w44Var.Z();
        p24 p24Var = w44Var.U0;
        if (p24Var != null) {
            p24Var.a();
        }
    }
}
