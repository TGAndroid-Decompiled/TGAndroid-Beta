package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
public final class kq4 extends Drawable {
    public final Drawable a;
    private final Path b;
    public boolean c = true;
    public final Paint d;
    public final Paint e;

    public kq4(Context context, int i, int i2) {
        this.a = context.getResources().getDrawable(i);
        if (i2 >= 0) {
            this.b = new Path();
            Paint paint = new Paint(1);
            this.d = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-16777216);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            paint.setPathEffect(new CornerPathEffect(pl.M(1.0f)));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            Paint paint2 = new Paint(1);
            this.e = paint2;
            paint2.setStyle(Paint.Style.FILL);
            int[] iArr = wtb.r8;
            paint2.setColor(wtb.w0(null, iArr[i2 % iArr.length], false));
            paint2.setPathEffect(new CornerPathEffect(pl.M(1.0f)));
            return;
        }
        this.b = null;
        this.d = null;
        this.e = null;
    }

    public final int a(float f) {
        return pl.W1(f, getBounds().left, getBounds().right);
    }

    public final int b(float f) {
        return pl.W1(f, getBounds().top, getBounds().bottom);
    }

    @Override
    public final void draw(Canvas canvas) {
        Path path = this.b;
        Drawable drawable = this.a;
        if (path != null) {
            canvas.saveLayerAlpha(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, 255);
            drawable.setBounds(getBounds());
            drawable.draw(canvas);
            boolean z = this.c;
            Paint paint = this.d;
            if (z) {
                this.b.rewind();
                this.b.moveTo(a(0.4871f), b(0.6025f));
                this.b.lineTo(a(0.8974f), b(0.6025f));
                this.b.lineTo(a(1.0f), b(0.7564f));
                this.b.lineTo(a(0.8974f), b(0.9102f));
                this.b.lineTo(a(0.4871f), b(0.9102f));
                this.b.close();
                this.c = false;
                paint.setStrokeWidth(pl.M(3.0f));
            }
            canvas.drawPath(this.b, paint);
            canvas.drawPath(this.b, this.e);
            canvas.restore();
            return;
        }
        drawable.setBounds(getBounds());
        drawable.draw(canvas);
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.a.getIntrinsicHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.a.getIntrinsicWidth();
    }

    @Override
    public final int getOpacity() {
        return this.a.getOpacity();
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.c = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
