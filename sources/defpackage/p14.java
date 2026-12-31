package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class p14 extends FrameLayout {
    public final byte a;
    public final w34 b;

    public p14(w34 w34Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = w34Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.a;
        w34 w34Var = this.b;
        switch (b) {
            case 0:
                o14 o14Var = w34Var.s0;
                if (view == w34Var.l0) {
                    canvas.save();
                    canvas.clipRect(0.0f, o14Var.getY() + o14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                ry3 ry3Var = w34Var.M;
                o14 o14Var2 = w34Var.c0;
                n24 n24Var = w34Var.T;
                if (view != n24Var && view != o14Var2) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                float y = ry3Var.getY() + ry3Var.getMeasuredHeight() + 1.0f;
                if (view == n24Var && o14Var2 != null) {
                    y = Math.max(y, o14Var2.getY() + o14Var2.getMeasuredHeight() + 1.0f);
                }
                canvas.clipRect(0.0f, y - (pm.M(16.0f) * w34Var.b.e), getMeasuredWidth(), getMeasuredHeight());
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
        }
    }
}
