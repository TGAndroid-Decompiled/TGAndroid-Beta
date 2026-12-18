package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class iw7 extends Drawable {
    public final Drawable a;
    public final Paint b;
    public final Paint c;
    public final hn d;
    public boolean e;

    public iw7(Context context) {
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new hn(new vf7(this, (byte) 12), 200L, i83.g, 0);
        this.a = y40.e(context, 2131231176);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cm.O(1.566f));
        paint.setColor(-1);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint2.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStrokeWidth(cm.O(4.5f));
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
            float O = cm.O(0.783f);
            float centerX = (bounds.centerX() - cm.M(9.0f)) + O;
            float centerY = (bounds.centerY() - cm.M(9.0f)) + O;
            float M = (cm.M(9.0f) + bounds.centerX()) - O;
            float M2 = (cm.M(9.0f) + bounds.centerY()) - O;
            if (this.e) {
                centerX = cm.U1(M, centerX, d);
                centerY = cm.U1(M2, centerY, d);
            } else {
                M = cm.U1(centerX, M, d);
                M2 = cm.U1(centerY, M2, d);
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
        return cm.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return cm.M(24.0f);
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
