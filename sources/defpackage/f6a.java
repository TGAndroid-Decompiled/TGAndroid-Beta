package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class f6a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final m6a d;

    public f6a(m6a m6aVar, Context context) {
        super(context);
        this.d = m6aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = yle.q1(0.15f, yle.u0(yle.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(q1);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.a;
        Paint paint2 = bf9.T;
        bf9.h(rectF, nm.P, path);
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
            m6a m6aVar = this.d;
            if (i5 < m6aVar.getChildCount()) {
                width = Math.min(width, m6aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, m6aVar.getChildAt(i5).getRight());
                i5++;
            } else {
                setPivotX((width + i6) / 2.0f);
                return;
            }
        }
    }
}
