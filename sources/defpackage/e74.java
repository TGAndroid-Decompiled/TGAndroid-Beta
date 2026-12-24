package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class e74 extends FrameLayout {
    public final Paint a;
    public final p94 b;

    public e74(p94 p94Var, Context context) {
        super(context);
        this.b = p94Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        p94 p94Var = this.b;
        d74 d74Var = p94Var.F0;
        float M = cn.M(50.0f) * p94Var.x1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = p94Var.y(l8c.tf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), d74Var.getExpandedOffset() + cn.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (d74Var.s != null) {
            canvas.save();
            float f = d74Var.g0 - d74Var.h0;
            float f2 = d74Var.w;
            if (f2 > 0.0f) {
                f = ((d74Var.s.getX() - d74Var.getScrollX()) * d74Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            d74Var.s.draw(canvas);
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
