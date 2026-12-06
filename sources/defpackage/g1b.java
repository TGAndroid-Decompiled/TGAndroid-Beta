package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class g1b extends View {
    public final Paint a;
    public final zm b;
    public final zm c;
    public float d;
    public float e;

    public g1b(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        kna knaVar = new kna(this, (byte) 17);
        n63 n63Var = n63.h;
        this.b = new zm(knaVar, 420L, n63Var, 0);
        this.c = new zm(new kna(this, (byte) 17), 420L, n63Var, 0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = false;
        float e = this.b.e(false, this.d);
        if (this.d > 0.0f) {
            z = true;
        }
        float d = this.c.d(z);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.e;
        RectF rectF = ul.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int r1 = svb.r1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(r1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(svb.r1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
