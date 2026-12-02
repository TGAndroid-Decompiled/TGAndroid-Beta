package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class j31 extends FrameLayout {
    public final tm a;
    public final tm b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final k31 f;

    public j31(k31 k31Var, Activity activity) {
        super(activity);
        this.f = k31Var;
        j63 j63Var = j63.h;
        this.a = new tm(320L, this, j63Var);
        this.b = new tm(320L, this, j63Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(ol.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i;
        k31 k31Var = this.f;
        float e = this.a.e(false, k31Var.a);
        if (k31Var.a >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        float d = this.b.d(z);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        RectF rectF = this.d;
        rectF.set(width - ol.O(13.0f), height - ol.O(13.0f), ol.O(13.0f) + width, ol.O(13.0f) + height);
        float currentTimeMillis = (((float) (System.currentTimeMillis() - this.e)) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i2 = 0; i2 < 4; i2++) {
            ya4 ya4Var = sj2.h;
            ya4Var.getInterpolation((currentTimeMillis - (i2 * 1350)) / 667.0f);
            max += ya4Var.getInterpolation((currentTimeMillis - (i + 667)) / 667.0f) * 250.0f;
        }
        int p1 = xtb.p1((1.0f - d) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(p1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, e) * (-360.0f), false, paint);
        if (e < 1.0f && d < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
