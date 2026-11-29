package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.style.ReplacementSpan;
public final class go3 extends ReplacementSpan {
    public final Paint a;
    private final Path b;
    public final float c;

    public go3() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.c = 3.25f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.N(1.25f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float L = f + hm.L(3.0f);
        float textSize = i4 - (paint.getTextSize() * 0.36f);
        int color = paint.getColor();
        Paint paint2 = this.a;
        paint2.setColor(color);
        this.b.rewind();
        Path path = this.b;
        float f2 = this.c;
        path.moveTo(L, textSize - hm.L(f2));
        this.b.lineTo(hm.L(f2) + L, textSize);
        this.b.lineTo(L, textSize + hm.L(f2));
        canvas.drawPath(this.b, paint2);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return hm.L(this.c + 3.0f + 1.0f);
    }
}
