package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class a34 extends FrameLayout {
    public final Paint a;
    public final m54 b;

    public a34(m54 m54Var, Context context) {
        super(context);
        this.b = m54Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        m54 m54Var = this.b;
        z24 z24Var = m54Var.C0;
        float M = bm.M(50.0f) * m54Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = m54Var.y(vxb.tf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), z24Var.getExpandedOffset() + bm.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (z24Var.s != null) {
            canvas.save();
            float f = z24Var.d0 - z24Var.e0;
            float f2 = z24Var.w;
            if (f2 > 0.0f) {
                f = ((z24Var.s.getX() - z24Var.getScrollX()) * z24Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            z24Var.s.draw(canvas);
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
