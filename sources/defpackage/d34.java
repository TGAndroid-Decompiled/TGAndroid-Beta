package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class d34 extends FrameLayout {
    public final Paint a;
    public final p54 b;

    public d34(p54 p54Var, Context context) {
        super(context);
        this.b = p54Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        p54 p54Var = this.b;
        c34 c34Var = p54Var.C0;
        float M = bm.M(50.0f) * p54Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = p54Var.y(gyb.tf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), c34Var.getExpandedOffset() + bm.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (c34Var.s != null) {
            canvas.save();
            float f = c34Var.d0 - c34Var.e0;
            float f2 = c34Var.w;
            if (f2 > 0.0f) {
                f = ((c34Var.s.getX() - c34Var.getScrollX()) * c34Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            c34Var.s.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b.Z();
    }
}
