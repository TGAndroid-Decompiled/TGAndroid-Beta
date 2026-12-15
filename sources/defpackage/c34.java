package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class c34 extends FrameLayout {
    public final Paint a;
    public final o54 b;

    public c34(o54 o54Var, Context context) {
        super(context);
        this.b = o54Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        o54 o54Var = this.b;
        b34 b34Var = o54Var.C0;
        float M = bm.M(50.0f) * o54Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = o54Var.y(cyb.tf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), b34Var.getExpandedOffset() + bm.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (b34Var.s != null) {
            canvas.save();
            float f = b34Var.d0 - b34Var.e0;
            float f2 = b34Var.w;
            if (f2 > 0.0f) {
                f = ((b34Var.s.getX() - b34Var.getScrollX()) * b34Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            b34Var.s.draw(canvas);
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
