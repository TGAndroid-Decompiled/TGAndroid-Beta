package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class j34 extends FrameLayout {
    public final byte a;
    public final u54 b;

    public j34(u54 u54Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = u54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.a;
        u54 u54Var = this.b;
        switch (b) {
            case 0:
                i34 i34Var = u54Var.s0;
                if (view == u54Var.l0) {
                    canvas.save();
                    canvas.clipRect(0.0f, i34Var.getY() + i34Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                b44 b44Var = u54Var.M;
                i34 i34Var2 = u54Var.c0;
                i44 i44Var = u54Var.T;
                if (view != i44Var && view != i34Var2) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                float y = b44Var.getY() + b44Var.getMeasuredHeight() + 1.0f;
                if (view == i44Var && i34Var2 != null) {
                    y = Math.max(y, i34Var2.getY() + i34Var2.getMeasuredHeight() + 1.0f);
                }
                canvas.clipRect(0.0f, y - (nm.M(16.0f) * u54Var.b.e), getMeasuredWidth(), getMeasuredHeight());
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
        }
    }
}
