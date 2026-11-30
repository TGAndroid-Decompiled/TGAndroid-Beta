package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class l04 extends FrameLayout {
    public final Paint a;
    public final x24 b;

    public l04(x24 x24Var, Context context) {
        super(context);
        this.b = x24Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        x24 x24Var = this.b;
        k04 k04Var = x24Var.C0;
        float M = gl.M(50.0f) * x24Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = x24Var.y(pqb.zf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), k04Var.getExpandedOffset() + gl.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (k04Var.s != null) {
            canvas.save();
            float f = k04Var.d0 - k04Var.e0;
            float f2 = k04Var.w;
            if (f2 > 0.0f) {
                f = ((k04Var.s.getX() - k04Var.getScrollX()) * k04Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            k04Var.s.draw(canvas);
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
