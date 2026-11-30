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
public final class of0 {
    public int a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public of0(wt wtVar) {
        this.h = wtVar;
        hn hnVar = new hn(true, true, true);
        this.d = hnVar;
        hn hnVar2 = new hn(true, true, true);
        this.e = hnVar2;
        this.f = new mm(wtVar, 0L, 300L, v43.h);
        this.b = false;
        hnVar.L = true;
        hnVar.w(hl.M(18.33f));
        hnVar.B = 0.6f;
        hnVar.x(hl.o());
        hnVar.q(false);
        hnVar.setCallback(wtVar);
        hnVar.N = 9999999;
        hnVar2.L = true;
        hnVar2.w(hl.M(14.0f));
        hnVar2.q(false);
        hnVar2.setCallback(wtVar);
        hnVar2.N = 9999999;
        this.g = wtVar.getContext().getResources().getDrawable(2131232877).mutate();
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        Drawable drawable = (Drawable) this.g;
        wt wtVar = (wt) this.h;
        RectF rectF = wtVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        hn hnVar = (hn) this.d;
        float i = hnVar.i();
        hn hnVar2 = (hn) this.e;
        float i2 = hnVar2.i();
        TextPaint textPaint = hnVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, se4.A(1.0f, wtVar.H, f5, -hl.M(1.0f)));
        canvas.translate(0.0f, (-hl.M(4.0f)) * f4);
        float S1 = hl.S1(1.0f, 0.86f, f4) * wtVar.H;
        canvas.scale(S1, S1, 0.0f, 0.0f);
        hnVar.o(0.0f, 0.0f, f, f2);
        hnVar.draw(canvas);
        canvas.restore();
        float d = ((mm) this.f).d(this.b);
        canvas.save();
        canvas.translate(0.0f, uv6.B(1.0f, f4, hl.M(4.0f), (hl.M(14.0f) * f4) + ((1.0f - wtVar.H) * f5 * f4) + (-hl.M(1.0f))));
        float S12 = hl.S1(1.15f, 0.9f, f4) * wtVar.H;
        canvas.scale(S12, S12, 0.0f, 0.0f);
        hnVar2.u(fn2.f(d, this.a, xrb.w0(null, xrb.q7, false)));
        if (d > 0.0f) {
            if (this.c != textPaint.getColor()) {
                int color = textPaint.getColor();
                this.c = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            drawable.setAlpha((int) (d * 255.0f));
            drawable.setBounds(0, ((int) (f2 - hl.M(16.0f))) / 2, hl.M(16.0f), ((int) (hl.M(16.0f) + f2)) / 2);
            drawable.draw(canvas);
        }
        hnVar2.o(hl.M(20.0f) * d, 0.0f, f, f2);
        hnVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - hl.M(12.0f), 0.0f, f, f2);
        wtVar.s0.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap b(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int v0 = xrb.v0(xrb.d6, (trb) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (v0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = v0;
                canvas.drawColor(v0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = v0;
            ((Canvas) this.e).drawColor(v0);
            ((Canvas) this.e).drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint);
        }
        return (Bitmap) this.d;
    }

    public of0(trb trbVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = trbVar;
    }
}
