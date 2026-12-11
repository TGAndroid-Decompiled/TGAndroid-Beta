package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class v3a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final d4a d;

    public v3a(d4a d4aVar, Context context) {
        super(context);
        this.d = d4aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int r1 = jwb.r1(0.15f, jwb.w0(jwb.o6, this.d.c));
        Paint paint = this.c;
        paint.setColor(r1);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.a;
        Paint paint2 = tc9.S;
        tc9.h(rectF, am.P, path);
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
            d4a d4aVar = this.d;
            if (i5 < d4aVar.getChildCount()) {
                width = Math.min(width, d4aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, d4aVar.getChildAt(i5).getRight());
                i5++;
            } else {
                setPivotX((width + i6) / 2.0f);
                return;
            }
        }
    }
}
