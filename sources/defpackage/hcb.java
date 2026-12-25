package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class hcb extends View {
    public final Paint a;
    public final io b;
    public final io c;
    public float d;
    public float e;

    public hcb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        gab gabVar = new gab(this, (byte) 5);
        k93 k93Var = k93.h;
        this.b = new io(gabVar, 420L, k93Var, 0);
        this.c = new io(new gab(this, (byte) 5), 420L, k93Var, 0);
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
        RectF rectF = cn.P;
        rectF.set(width - f2, height - f2, width + f2, height + f2);
        int q1 = d7c.q1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(q1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (e > 0.0f) {
            paint.setColor(d7c.q1(e, -1));
            canvas.drawArc(rectF, 135.0f, f * 270.0f, false, paint);
        }
    }
}
