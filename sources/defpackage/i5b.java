package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class i5b extends View {
    public final Paint a;
    public final gn b;
    public final gn c;
    public float d;
    public float e;

    public i5b(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        jha jhaVar = new jha(this, (byte) 22);
        a73 a73Var = a73.h;
        this.b = new gn(jhaVar, 420L, a73Var, 0);
        this.c = new gn(new jha(this, (byte) 22), 420L, a73Var, 0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = false;
        float f = this.b.f(false, this.d);
        if (this.d > 0.0f) {
            z = true;
        }
        float e = this.c.e(z);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f2 = this.e;
        RectF rectF = bm.P;
        rectF.set(width - f2, height - f2, width + f2, height + f2);
        int p1 = p0c.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (e > 0.0f) {
            paint.setColor(p0c.p1(e, -1));
            canvas.drawArc(rectF, 135.0f, f * 270.0f, false, paint);
        }
    }
}
