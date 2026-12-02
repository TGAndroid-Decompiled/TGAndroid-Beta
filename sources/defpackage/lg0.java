package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class lg0 {
    public int a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public lg0(iu iuVar) {
        this.h = iuVar;
        tn tnVar = new tn(true, true, true);
        this.d = tnVar;
        tn tnVar2 = new tn(true, true, true);
        this.e = tnVar2;
        this.f = new tm(iuVar, 0L, 300L, j63.h);
        this.b = false;
        tnVar.L = true;
        tnVar.w(ol.M(18.33f));
        tnVar.B = 0.6f;
        tnVar.x(ol.o());
        tnVar.q(false);
        tnVar.setCallback(iuVar);
        tnVar.N = 9999999;
        tnVar2.L = true;
        tnVar2.w(ol.M(14.0f));
        tnVar2.q(false);
        tnVar2.setCallback(iuVar);
        tnVar2.N = 9999999;
        this.g = iuVar.getContext().getResources().getDrawable(2131232878).mutate();
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        Drawable drawable = (Drawable) this.g;
        iu iuVar = (iu) this.h;
        RectF rectF = iuVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        tn tnVar = (tn) this.d;
        float i = tnVar.i();
        tn tnVar2 = (tn) this.e;
        float i2 = tnVar2.i();
        TextPaint textPaint = tnVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, jg4.A(1.0f, iuVar.H, f5, -ol.M(1.0f)));
        canvas.translate(0.0f, (-ol.M(4.0f)) * f4);
        float S1 = ol.S1(1.0f, 0.86f, f4) * iuVar.H;
        canvas.scale(S1, S1, 0.0f, 0.0f);
        tnVar.o(0.0f, 0.0f, f, f2);
        tnVar.draw(canvas);
        canvas.restore();
        float d = ((tm) this.f).d(this.b);
        canvas.save();
        canvas.translate(0.0f, ny6.B(1.0f, f4, ol.M(4.0f), (ol.M(14.0f) * f4) + ((1.0f - iuVar.H) * f5 * f4) + (-ol.M(1.0f))));
        float S12 = ol.S1(1.15f, 0.9f, f4) * iuVar.H;
        canvas.scale(S12, S12, 0.0f, 0.0f);
        tnVar2.u(lo2.f(d, this.a, xtb.w0(null, xtb.q7, false)));
        if (d > 0.0f) {
            if (this.c != textPaint.getColor()) {
                int color = textPaint.getColor();
                this.c = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            drawable.setAlpha((int) (d * 255.0f));
            drawable.setBounds(0, ((int) (f2 - ol.M(16.0f))) / 2, ol.M(16.0f), ((int) (ol.M(16.0f) + f2)) / 2);
            drawable.draw(canvas);
        }
        tnVar2.o(ol.M(20.0f) * d, 0.0f, f, f2);
        tnVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - ol.M(12.0f), 0.0f, f, f2);
        iuVar.s0.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap b(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int v0 = xtb.v0(xtb.d6, (stb) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (v0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = v0;
                canvas.drawColor(v0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = v0;
            ((Canvas) this.e).drawColor(v0);
            ((Canvas) this.e).drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
        }
        return (Bitmap) this.d;
    }

    public lg0(stb stbVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = stbVar;
    }
}
