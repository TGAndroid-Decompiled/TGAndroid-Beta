package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class l14 extends FrameLayout {
    public final Paint a;
    public final x34 b;

    public l14(x34 x34Var, Context context) {
        super(context);
        this.b = x34Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        x34 x34Var = this.b;
        k14 k14Var = x34Var.C0;
        float M = gl.M(50.0f) * x34Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = x34Var.y(ctb.zf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), k14Var.getExpandedOffset() + gl.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (k14Var.s != null) {
            canvas.save();
            float f = k14Var.d0 - k14Var.e0;
            float f2 = k14Var.w;
            if (f2 > 0.0f) {
                f = ((k14Var.s.getX() - k14Var.getScrollX()) * k14Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            k14Var.s.draw(canvas);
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
