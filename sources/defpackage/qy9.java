package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class qy9 extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final zy9 d;

    public qy9(zy9 zy9Var, Context context) {
        super(context);
        this.d = zy9Var;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = pqb.p1(0.15f, pqb.v0(pqb.o6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.a;
        Paint paint2 = f79.S;
        f79.h(rectF, gl.P, path);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            zy9 zy9Var = this.d;
            if (i5 < zy9Var.getChildCount()) {
                width = Math.min(width, zy9Var.getChildAt(i5).getLeft());
                i6 = Math.max(i6, zy9Var.getChildAt(i5).getRight());
                i5++;
            } else {
                setPivotX((width + i6) / 2.0f);
                return;
            }
        }
    }
}
