package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class hw9 extends Drawable {
    public final RectF a = new RectF();
    public final Paint b;
    public final TextPaint c;
    public int d;
    public String e;
    public final int f;
    public int g;
    public final short h;

    public hw9(int i) {
        String M0;
        Paint paint = new Paint(1);
        this.b = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.g = 255;
        this.h = (short) 255;
        this.f = i;
        ck9.p(textPaint, gl.M(11.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(1.0f));
        if (i != 0) {
            if (i != 2) {
                M0 = sc6.M0(2131750800, null);
            } else {
                M0 = sc6.M0(2131744992, null);
            }
        } else {
            M0 = sc6.M0(2131745582, null);
        }
        this.e = M0;
        this.d = (int) Math.ceil(textPaint.measureText(M0));
    }

    public final void a() {
        String M0;
        int i = this.f;
        if (i != 0) {
            if (i != 2) {
                M0 = sc6.M0(2131750800, null);
            } else {
                M0 = sc6.M0(2131744992, null);
            }
        } else {
            M0 = sc6.M0(2131745582, null);
        }
        if (!M0.equals(this.e)) {
            this.e = M0;
            this.d = (int) Math.ceil(this.c.measureText(M0));
        }
    }

    public final void b(int i) {
        this.c.setColor(i);
        this.b.setColor(i);
        this.g = Color.alpha(i);
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.a;
        rectF.set(bounds);
        canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), this.b);
        canvas.drawText(this.e, rectF.left + gl.M(5.0f), rectF.top + gl.M(12.0f), this.c);
    }

    @Override
    public final int getIntrinsicHeight() {
        return gl.M(16.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return gl.M(10.0f) + this.d;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        if (this.h != i) {
            int i2 = (int) ((i / 255.0f) * this.g);
            this.b.setAlpha(i2);
            this.c.setAlpha(i2);
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
