package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class a03 extends Drawable {
    public final byte a = 0;
    public final TextPaint b;
    public String c;
    public final RectF d;
    public float e;
    public final Paint f;
    public final Object g;

    public a03(ow9 ow9Var) {
        this.g = ow9Var;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Paint(1);
        String M0 = qf6.M0(2131743110, null);
        this.c = M0;
        this.d = new RectF();
        textPaint.setTextSize(pl.M(11.0f));
        textPaint.setTypeface(pl.o());
        textPaint.setColor(-1);
        this.e = textPaint.measureText(M0);
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        TextPaint textPaint = this.b;
        Object obj = this.g;
        Paint paint = this.f;
        RectF rectF = this.d;
        switch (b) {
            case 0:
                Rect bounds = getBounds();
                rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), (TextPaint) paint);
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(pl.M(2.0f) + bounds.left, pl.M(1.0f) + bounds.top, drawable.getIntrinsicWidth() + pl.M(2.0f) + bounds.left, drawable.getIntrinsicHeight() + pl.M(1.0f) + getBounds().top);
                drawable.draw(canvas);
                String str = this.c;
                if (str != null) {
                    canvas.drawText(str, pl.M(16.5f) + bounds.left, pl.M(13.0f) + bounds.top, textPaint);
                    return;
                }
                return;
            default:
                Rect bounds2 = getBounds();
                int i = bounds2.left;
                int M = pl.M(6.0f) + bounds2.left;
                float f = this.e;
                rectF.set(pl.M(6.0f) + i, bounds2.top, ep9.v(16.0f, (int) Math.ceil(f), M), bounds2.bottom);
                ow9 ow9Var = (ow9) obj;
                paint.setColor(mo2.f(ow9Var.x0, -12761513, -1163700));
                canvas.drawRoundRect(rectF, pl.M(9.0f), pl.M(9.0f), paint);
                Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                canvas.drawText(this.c, rectF.centerX() - (f / 2.0f), zt2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF.centerY()), textPaint);
                if (ow9Var.w0) {
                    paint.setColor(-1163700);
                    canvas.drawCircle(rectF.right + pl.M(10.0f), rectF.centerY(), pl.M(4.0f), paint);
                    return;
                }
                return;
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return pl.M(18.0f);
            default:
                return pl.M(18.0f);
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        int i;
        switch (this.a) {
            case 0:
                return (int) (pl.M(23.0f) + this.e);
            default:
                int v = ep9.v(16.0f, (int) Math.ceil(this.e), pl.M(6.0f));
                if (((ow9) this.g).w0) {
                    i = pl.M(14.0f);
                } else {
                    i = 0;
                }
                return v + i;
        }
    }

    @Override
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -1;
            default:
                return -3;
        }
    }

    @Override
    public final void setAlpha(int i) {
        byte b = this.a;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    public a03(Context context) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.f = textPaint2;
        this.d = new RectF();
        textPaint.setColor(-1);
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(12.0f));
        textPaint2.setColor(-6915073);
        this.g = context.getDrawable(2131231935);
    }
}
