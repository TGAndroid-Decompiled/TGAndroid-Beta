package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class gq7 extends Drawable {
    public final Drawable a;
    public final Paint b;
    public final Paint c;
    public final gn d;
    public boolean e;

    public gq7(Context context) {
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new gn(new ca7(this, (byte) 10), 200L, f73.g, 0);
        this.a = o40.e(context, 2131231176);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.O(1.566f));
        paint.setColor(-1);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint2.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStrokeWidth(bm.O(4.5f));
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
        float d = this.d.d(this.e);
        if (d > 0.0f) {
            float O = bm.O(0.783f);
            float centerX = (bounds.centerX() - bm.M(9.0f)) + O;
            float centerY = (bounds.centerY() - bm.M(9.0f)) + O;
            float M = (bm.M(9.0f) + bounds.centerX()) - O;
            float M2 = (bm.M(9.0f) + bounds.centerY()) - O;
            if (this.e) {
                centerX = bm.U1(M, centerX, d);
                centerY = bm.U1(M2, centerY, d);
            } else {
                M = bm.U1(centerX, M, d);
                M2 = bm.U1(centerY, M2, d);
            }
            float f = M2;
            float f2 = centerX;
            float f3 = centerY;
            float f4 = M;
            canvas.drawLine(f2, f3, f4, f, this.c);
            Paint paint = this.b;
            paint.setAlpha((int) (Math.min(1.0f, d * 10.0f) * 255.0f));
            canvas.drawLine(f2, f3, f4, f, paint);
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return bm.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return bm.M(24.0f);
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
