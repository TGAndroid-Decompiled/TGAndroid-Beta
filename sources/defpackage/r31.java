package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class r31 extends FrameLayout {
    public final gn a;
    public final gn b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final s31 f;

    public r31(s31 s31Var, Activity activity) {
        super(activity);
        this.f = s31Var;
        a73 a73Var = a73.h;
        this.a = new gn(320L, this, a73Var);
        this.b = new gn(320L, this, a73Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(bm.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i;
        s31 s31Var = this.f;
        float f = this.a.f(false, s31Var.a);
        if (s31Var.a >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        float e = this.b.e(z);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        RectF rectF = this.d;
        rectF.set(width - bm.O(13.0f), height - bm.O(13.0f), bm.O(13.0f) + width, bm.O(13.0f) + height);
        float currentTimeMillis = (((float) (System.currentTimeMillis() - this.e)) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i2 = 0; i2 < 4; i2++) {
            sb4 sb4Var = nk2.h;
            sb4Var.getInterpolation((currentTimeMillis - (i2 * 1350)) / 667.0f);
            max += sb4Var.getInterpolation((currentTimeMillis - (i + 667)) / 667.0f) * 250.0f;
        }
        int p1 = p0c.p1((1.0f - e) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(p1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, f) * (-360.0f), false, paint);
        if (f < 1.0f && e < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
