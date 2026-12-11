package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class m24 extends FrameLayout {
    public final Paint a;
    public final y44 b;

    public m24(y44 y44Var, Context context) {
        super(context);
        this.b = y44Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        y44 y44Var = this.b;
        l24 l24Var = y44Var.C0;
        float M = am.M(50.0f) * y44Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = y44Var.y(jwb.zf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), l24Var.getExpandedOffset() + am.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (l24Var.s != null) {
            canvas.save();
            float f = l24Var.d0 - l24Var.e0;
            float f2 = l24Var.w;
            if (f2 > 0.0f) {
                f = ((l24Var.s.getX() - l24Var.getScrollX()) * l24Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            l24Var.s.draw(canvas);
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
