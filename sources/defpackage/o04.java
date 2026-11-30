package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class o04 extends FrameLayout {
    public final Paint a;
    public final a34 b;

    public o04(a34 a34Var, Context context) {
        super(context);
        this.b = a34Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a34 a34Var = this.b;
        n04 n04Var = a34Var.C0;
        float M = hl.M(50.0f) * a34Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int x = a34Var.x(xrb.zf);
        Paint paint = this.a;
        paint.setColor(x);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), n04Var.getExpandedOffset() + hl.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (n04Var.s != null) {
            canvas.save();
            float f = n04Var.d0 - n04Var.e0;
            float f2 = n04Var.w;
            if (f2 > 0.0f) {
                f = ((n04Var.s.getX() - n04Var.getScrollX()) * n04Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            n04Var.s.draw(canvas);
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
