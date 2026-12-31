package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class h0a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final n0a d;

    public h0a(n0a n0aVar, Context context) {
        super(context);
        this.d = n0aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = ave.q1(0.15f, ave.u0(ave.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(q1);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.a;
        Paint paint2 = q99.T;
        q99.h(rectF, pm.P, path);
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
            n0a n0aVar = this.d;
            if (i5 < n0aVar.getChildCount()) {
                width = Math.min(width, n0aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, n0aVar.getChildAt(i5).getRight());
                i5++;
            } else {
                setPivotX((width + i6) / 2.0f);
                return;
            }
        }
    }
}
