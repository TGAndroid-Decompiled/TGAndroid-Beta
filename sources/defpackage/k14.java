package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class k14 extends FrameLayout {
    public final Paint a;
    public final w34 b;

    public k14(w34 w34Var, Context context) {
        super(context);
        this.b = w34Var;
        this.a = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        w34 w34Var = this.b;
        j14 j14Var = w34Var.C0;
        float M = gl.M(50.0f) * w34Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = w34Var.y(zsb.zf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), j14Var.getExpandedOffset() + gl.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (j14Var.s != null) {
            canvas.save();
            float f = j14Var.d0 - j14Var.e0;
            float f2 = j14Var.w;
            if (f2 > 0.0f) {
                f = ((j14Var.s.getX() - j14Var.getScrollX()) * j14Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            j14Var.s.draw(canvas);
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
