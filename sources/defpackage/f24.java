package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class f24 extends FrameLayout {
    public final Paint a;
    public final r44 b;

    public f24(r44 r44Var, Context context) {
        super(context);
        this.b = r44Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        r44 r44Var = this.b;
        e24 e24Var = r44Var.C0;
        float M = ol.M(50.0f) * r44Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int x = r44Var.x(wtb.zf);
        Paint paint = this.a;
        paint.setColor(x);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), e24Var.getExpandedOffset() + ol.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (e24Var.s != null) {
            canvas.save();
            float f = e24Var.d0 - e24Var.e0;
            float f2 = e24Var.w;
            if (f2 > 0.0f) {
                f = ((e24Var.s.getX() - e24Var.getScrollX()) * e24Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            e24Var.s.draw(canvas);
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
