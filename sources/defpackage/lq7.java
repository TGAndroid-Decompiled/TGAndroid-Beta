package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class lq7 extends Drawable {
    public final Drawable a;
    public final Paint b;
    public final Paint c;
    public final sn d;
    public boolean e;

    public lq7(Context context) {
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new sn(new av6(this, (byte) 20), 200L, h63.g, 0);
        this.a = h50.e(context, 2131231177);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(nm.O(1.566f));
        paint.setColor(-1);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint2.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStrokeWidth(nm.O(4.5f));
        paint2.setColor(-65536);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
        Drawable drawable = this.a;
        drawable.setBounds(bounds);
        drawable.draw(canvas);
        float e = this.d.e(this.e);
        if (e > 0.0f) {
            float O = nm.O(0.783f);
            float centerX = (bounds.centerX() - nm.M(9.0f)) + O;
            float centerY = (bounds.centerY() - nm.M(9.0f)) + O;
            float M = (nm.M(9.0f) + bounds.centerX()) - O;
            float M2 = (nm.M(9.0f) + bounds.centerY()) - O;
            if (this.e) {
                centerX = nm.V1(M, centerX, e);
                centerY = nm.V1(M2, centerY, e);
            } else {
                M = nm.V1(centerX, M, e);
                M2 = nm.V1(centerY, M2, e);
            }
            float f = M2;
            float f2 = centerX;
            float f3 = centerY;
            float f4 = M;
            canvas.drawLine(f2, f3, f4, f, this.c);
            Paint paint = this.b;
            paint.setAlpha((int) (Math.min(1.0f, e * 10.0f) * 255.0f));
            canvas.drawLine(f2, f3, f4, f, paint);
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return nm.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return nm.M(24.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
