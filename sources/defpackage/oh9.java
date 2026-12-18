package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class oh9 extends Drawable {
    public final View a;
    public final Paint b;
    private final Path c;
    public int d;
    public boolean e;
    public final hn f;

    public oh9(View view) {
        Paint paint = new Paint(1);
        this.b = paint;
        Path path = new Path();
        this.c = path;
        this.d = 255;
        this.a = view;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cm.M(1.0f));
        this.f = new hn(view, 0L, 350L, i83.h);
        float O = cm.O(4.66f);
        float O2 = cm.O(2.16f);
        path.rewind();
        path.moveTo(O / 2.0f, 0.0f);
        float f = (-O) / 2.0f;
        path.lineTo(f, 0.0f);
        float f2 = f + O2;
        path.lineTo(f2, -O2);
        path.moveTo(f, 0.0f);
        path.lineTo(f2, O2);
    }

    @Override
    public final void draw(Canvas canvas) {
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        float d = this.f.d(this.e);
        float O = cm.O(2.51f);
        canvas.save();
        canvas.translate(centerX, centerY);
        canvas.save();
        canvas.translate(O, O);
        canvas.rotate(45.0f);
        canvas.scale(cm.U1(-1.0f, 1.0f, d), 1.0f);
        Path path = this.c;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.restore();
        canvas.save();
        float f = -O;
        canvas.translate(f, f);
        canvas.rotate(225.0f);
        canvas.scale(cm.U1(-1.0f, 1.0f, d), 1.0f);
        canvas.drawPath(this.c, paint);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.d = i;
        this.b.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
