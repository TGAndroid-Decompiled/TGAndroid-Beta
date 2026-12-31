package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class s31 extends FrameLayout {
    public final un a;
    public final un b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final t31 f;

    public s31(t31 t31Var, Activity activity) {
        super(activity);
        this.f = t31Var;
        t43 t43Var = t43.h;
        this.a = new un(320L, this, t43Var);
        this.b = new un(320L, this, t43Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(pm.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i;
        t31 t31Var = this.f;
        float f = this.a.f(false, t31Var.a);
        if (t31Var.a >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        float e = this.b.e(z);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        RectF rectF = this.d;
        rectF.set(width - pm.O(13.0f), height - pm.O(13.0f), pm.O(13.0f) + width, pm.O(13.0f) + height);
        float currentTimeMillis = (((float) (System.currentTimeMillis() - this.e)) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i2 = 0; i2 < 4; i2++) {
            pa4 pa4Var = mi2.h;
            pa4Var.getInterpolation((currentTimeMillis - (i2 * 1350)) / 667.0f);
            max += pa4Var.getInterpolation((currentTimeMillis - (i + 667)) / 667.0f) * 250.0f;
        }
        int q1 = ave.q1((1.0f - e) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(q1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, f) * (-360.0f), false, paint);
        if (f < 1.0f && e < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
