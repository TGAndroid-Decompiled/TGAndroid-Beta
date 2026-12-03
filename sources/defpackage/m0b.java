package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
public final class m0b extends hr2 {
    public final a61 c;
    public final Paint d;
    private final Path e;
    public final long f;
    public float h;

    public m0b(a61 a61Var, int i) {
        super(a61Var);
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.e = path;
        this.f = System.currentTimeMillis();
        this.h = 1.0f;
        this.c = a61Var;
        ((Paint) this.b).setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(i);
        path.rewind();
        path.moveTo(-ol.O(2.91f), ol.O(1.08f));
        path.lineTo(0.0f, -ol.O(1.08f));
        path.lineTo(ol.O(2.91f), ol.O(1.08f));
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        Paint paint = (Paint) this.b;
        paint.setAlpha((int) (this.h * 255.0f));
        canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint);
        float currentTimeMillis = ((float) ((System.currentTimeMillis() - this.f) % 400)) / 400.0f;
        Paint paint2 = this.d;
        int alpha = paint2.getAlpha();
        paint2.setAlpha((int) (alpha * this.h));
        paint2.setStrokeWidth(ol.O(1.33f));
        canvas.save();
        cn9.n(cq1.e(1.166f, 2.0f, ol.O(2.16f) * 3.0f), 2.0f, getBounds().centerY(), getBounds().centerX(), canvas);
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                f = 1.0f - currentTimeMillis;
            } else if (i == 3) {
                f = currentTimeMillis;
            } else {
                f = 1.0f;
            }
            paint2.setAlpha((int) (f * 255.0f * this.h));
            canvas.save();
            float S1 = ol.S1(0.5f, 1.0f, f);
            canvas.scale(S1, S1);
            canvas.drawPath(this.e, paint2);
            canvas.restore();
            canvas.translate(0.0f, ol.O(3.3260002f) * f);
        }
        canvas.restore();
        paint2.setAlpha(alpha);
        a61 a61Var = this.c;
        if (a61Var != null) {
            a61Var.invalidate();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return ol.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return ol.M(18.0f);
    }

    @Override
    public final void setAlpha(int i) {
        this.h = i / 255.0f;
    }
}
