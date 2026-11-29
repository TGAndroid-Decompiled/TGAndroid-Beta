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
public final class og0 {
    public int a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public og0(wu wuVar) {
        this.h = wuVar;
        io ioVar = new io(true, true, true);
        this.d = ioVar;
        io ioVar2 = new io(true, true, true);
        this.e = ioVar2;
        this.f = new mn(wuVar, 0L, 300L, r53.h);
        this.b = false;
        ioVar.L = true;
        ioVar.w(hm.L(18.33f));
        ioVar.B = 0.6f;
        ioVar.x(hm.o());
        ioVar.q(false);
        ioVar.setCallback(wuVar);
        ioVar.N = 9999999;
        ioVar2.L = true;
        ioVar2.w(hm.L(14.0f));
        ioVar2.q(false);
        ioVar2.setCallback(wuVar);
        ioVar2.N = 9999999;
        this.g = wuVar.getContext().getResources().getDrawable(2131232875).mutate();
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        Drawable drawable = (Drawable) this.g;
        wu wuVar = (wu) this.h;
        RectF rectF = wuVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        io ioVar = (io) this.d;
        float i = ioVar.i();
        io ioVar2 = (io) this.e;
        float i2 = ioVar2.i();
        TextPaint textPaint = ioVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, te4.A(1.0f, wuVar.H, f5, -hm.L(1.0f)));
        canvas.translate(0.0f, (-hm.L(4.0f)) * f4);
        float R1 = hm.R1(1.0f, 0.86f, f4) * wuVar.H;
        canvas.scale(R1, R1, 0.0f, 0.0f);
        ioVar.o(0.0f, 0.0f, f, f2);
        ioVar.draw(canvas);
        canvas.restore();
        float d = ((mn) this.f).d(this.b);
        canvas.save();
        canvas.translate(0.0f, ow6.B(1.0f, f4, hm.L(4.0f), (hm.L(14.0f) * f4) + ((1.0f - wuVar.H) * f5 * f4) + (-hm.L(1.0f))));
        float R12 = hm.R1(1.15f, 0.9f, f4) * wuVar.H;
        canvas.scale(R12, R12, 0.0f, 0.0f);
        ioVar2.u(co2.f(d, this.a, brb.w0(null, brb.q7, false)));
        if (d > 0.0f) {
            if (this.c != textPaint.getColor()) {
                int color = textPaint.getColor();
                this.c = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            drawable.setAlpha((int) (d * 255.0f));
            drawable.setBounds(0, ((int) (f2 - hm.L(16.0f))) / 2, hm.L(16.0f), ((int) (hm.L(16.0f) + f2)) / 2);
            drawable.draw(canvas);
        }
        ioVar2.o(hm.L(20.0f) * d, 0.0f, f, f2);
        ioVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - hm.L(12.0f), 0.0f, f, f2);
        wuVar.s0.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap b(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int v0 = brb.v0(brb.d6, (wqb) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (v0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = v0;
                canvas.drawColor(v0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = v0;
            ((Canvas) this.e).drawColor(v0);
            ((Canvas) this.e).drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
        }
        return (Bitmap) this.d;
    }

    public og0(wqb wqbVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = wqbVar;
    }
}
