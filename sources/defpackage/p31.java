package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class p31 extends FrameLayout {
    public final zm a;
    public final zm b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final q31 f;

    public p31(q31 q31Var, Activity activity) {
        super(activity);
        this.f = q31Var;
        n63 n63Var = n63.h;
        this.a = new zm(320L, this, n63Var);
        this.b = new zm(320L, this, n63Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(ul.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i;
        q31 q31Var = this.f;
        float e = this.a.e(false, q31Var.a);
        if (q31Var.a >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        float d = this.b.d(z);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        RectF rectF = this.d;
        rectF.set(width - ul.O(13.0f), height - ul.O(13.0f), ul.O(13.0f) + width, ul.O(13.0f) + height);
        float currentTimeMillis = (((float) (System.currentTimeMillis() - this.e)) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i2 = 0; i2 < 4; i2++) {
            bb4 bb4Var = xj2.h;
            bb4Var.getInterpolation((currentTimeMillis - (i2 * 1350)) / 667.0f);
            max += bb4Var.getInterpolation((currentTimeMillis - (i + 667)) / 667.0f) * 250.0f;
        }
        int r1 = svb.r1((1.0f - d) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(r1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, e) * (-360.0f), false, paint);
        if (e < 1.0f && d < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
