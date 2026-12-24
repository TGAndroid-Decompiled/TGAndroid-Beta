package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class mea extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final uea d;

    public mea(uea ueaVar, Context context) {
        super(context);
        this.d = ueaVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = l8c.q1(0.15f, l8c.u0(l8c.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(q1);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.a;
        Paint paint2 = qm9.T;
        qm9.h(rectF, cn.P, path);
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
            uea ueaVar = this.d;
            if (i5 < ueaVar.getChildCount()) {
                width = Math.min(width, ueaVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, ueaVar.getChildAt(i5).getRight());
                i5++;
            } else {
                setPivotX((width + i6) / 2.0f);
                return;
            }
        }
    }
}
