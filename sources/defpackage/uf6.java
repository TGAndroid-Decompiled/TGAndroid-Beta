package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class uf6 extends Drawable {
    public static final Paint k = new Paint();
    public static TextPaint l;
    public static TextPaint m;
    public static TextPaint n;
    public StaticLayout b;
    public float c;
    public float d;
    public float e;
    public final boolean g;
    public final TextPaint h;
    public final z6c j;
    public final RectF a = new RectF();
    public final StringBuilder f = new StringBuilder(5);
    public float i = 1.0f;

    public uf6(int i, z6c z6cVar) {
        this.g = i;
        this.j = z6cVar;
        if (i == 0) {
            TextPaint textPaint = l;
            if (textPaint == null) {
                textPaint = new TextPaint(1);
                l = textPaint;
            }
            textPaint.setTextSize(cn.M(28.0f));
            k.setColor(d7c.u0(d7c.si, z6cVar));
            l.setColor(d7c.u0(d7c.ti, z6cVar));
            this.h = l;
        } else if (i == 1) {
            TextPaint textPaint2 = m;
            if (textPaint2 == null) {
                textPaint2 = new TextPaint(1);
                m = textPaint2;
            }
            textPaint2.setColor(-1);
            m.setTextSize(cn.M(13.0f));
            m.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            this.h = m;
        } else {
            TextPaint textPaint3 = n;
            if (textPaint3 == null) {
                textPaint3 = new TextPaint(1);
                n = textPaint3;
            }
            textPaint3.setColor(-1);
            n.setTextSize(d7c.X2.getTextSize() * 0.75f);
            n.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            this.h = n;
        }
    }

    public final void a(String str) {
        StringBuilder sb = this.f;
        sb.setLength(0);
        if (str != null && str.length() > 0) {
            sb.append(str.substring(0, 1));
        }
        if (sb.length() > 0) {
            try {
                StaticLayout staticLayout = new StaticLayout(sb.toString().toUpperCase(), this.h, cn.M(100.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.b = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    this.e = this.b.getLineLeft(0);
                    this.c = this.b.getLineWidth(0);
                    this.d = this.b.getLineBottom(0);
                    return;
                }
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        this.b = null;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds == null) {
            return;
        }
        if (!this.g) {
            int i = d7c.si;
            z6c z6cVar = this.j;
            int u0 = d7c.u0(i, z6cVar);
            Paint paint = k;
            paint.setColor(u0);
            this.h.setColor(d7c.u0(d7c.ti, z6cVar));
            RectF rectF = this.a;
            rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
            canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), paint);
        }
        canvas.save();
        float f = this.i;
        if (f != 1.0f) {
            canvas.scale(f, f, bounds.centerX(), bounds.centerY());
        }
        if (this.b != null) {
            float width = bounds.width();
            canvas.translate(bs1.x(width, this.c, 2.0f, bounds.left) - this.e, bs1.x(width, this.d, 2.0f, bounds.top));
            this.b.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return 0;
    }

    @Override
    public final int getIntrinsicWidth() {
        return 0;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.h.setAlpha(i);
        k.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
