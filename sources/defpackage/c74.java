package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class c74 extends FrameLayout {
    public final Paint a;
    public final n94 b;

    public c74(n94 n94Var, Context context) {
        super(context);
        this.b = n94Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        n94 n94Var = this.b;
        b74 b74Var = n94Var.F0;
        float M = cn.M(50.0f) * n94Var.x1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = n94Var.y(d7c.tf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), b74Var.getExpandedOffset() + cn.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (b74Var.s != null) {
            canvas.save();
            float f = b74Var.g0 - b74Var.h0;
            float f2 = b74Var.w;
            if (f2 > 0.0f) {
                f = ((b74Var.s.getX() - b74Var.getScrollX()) * b74Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            b74Var.s.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b.Y();
    }
}
