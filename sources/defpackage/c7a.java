package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class c7a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final k7a d;

    public c7a(k7a k7aVar, Context context) {
        super(context);
        this.d = k7aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = p0c.p1(0.15f, p0c.u0(p0c.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.a;
        Paint paint2 = wf9.T;
        wf9.h(rectF, bm.P, path);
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
            k7a k7aVar = this.d;
            if (i5 < k7aVar.getChildCount()) {
                width = Math.min(width, k7aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, k7aVar.getChildAt(i5).getRight());
                i5++;
            } else {
                setPivotX((width + i6) / 2.0f);
                return;
            }
        }
    }
}
