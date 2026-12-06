package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class k24 extends FrameLayout {
    public final Paint a;
    public final w44 b;

    public k24(w44 w44Var, Context context) {
        super(context);
        this.b = w44Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        w44 w44Var = this.b;
        j24 j24Var = w44Var.C0;
        float M = ul.M(50.0f) * w44Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = w44Var.y(svb.zf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), j24Var.getExpandedOffset() + ul.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (j24Var.s != null) {
            canvas.save();
            float f = j24Var.d0 - j24Var.e0;
            float f2 = j24Var.w;
            if (f2 > 0.0f) {
                f = ((j24Var.s.getX() - j24Var.getScrollX()) * j24Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            j24Var.s.draw(canvas);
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
