package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class g24 extends FrameLayout {
    public final Paint a;
    public final s44 b;

    public g24(s44 s44Var, Context context) {
        super(context);
        this.b = s44Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s44 s44Var = this.b;
        f24 f24Var = s44Var.C0;
        float M = pl.M(50.0f) * s44Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int x = s44Var.x(lvb.zf);
        Paint paint = this.a;
        paint.setColor(x);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), f24Var.getExpandedOffset() + pl.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (f24Var.s != null) {
            canvas.save();
            float f = f24Var.d0 - f24Var.e0;
            float f2 = f24Var.w;
            if (f2 > 0.0f) {
                f = ((f24Var.s.getX() - f24Var.getScrollX()) * f24Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            f24Var.s.draw(canvas);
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
