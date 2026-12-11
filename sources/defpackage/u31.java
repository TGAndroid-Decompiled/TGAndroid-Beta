package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class u31 extends FrameLayout {
    public final fn a;
    public final fn b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final v31 f;

    public u31(v31 v31Var, Activity activity) {
        super(activity);
        this.f = v31Var;
        r63 r63Var = r63.h;
        this.a = new fn(320L, this, r63Var);
        this.b = new fn(320L, this, r63Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(am.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i;
        v31 v31Var = this.f;
        float e = this.a.e(false, v31Var.a);
        if (v31Var.a >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        float d = this.b.d(z);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        RectF rectF = this.d;
        rectF.set(width - am.O(13.0f), height - am.O(13.0f), am.O(13.0f) + width, am.O(13.0f) + height);
        float currentTimeMillis = (((float) (System.currentTimeMillis() - this.e)) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i2 = 0; i2 < 4; i2++) {
            eb4 eb4Var = bk2.h;
            eb4Var.getInterpolation((currentTimeMillis - (i2 * 1350)) / 667.0f);
            max += eb4Var.getInterpolation((currentTimeMillis - (i + 667)) / 667.0f) * 250.0f;
        }
        int r1 = jwb.r1((1.0f - d) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(r1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, e) * (-360.0f), false, paint);
        if (e < 1.0f && d < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
