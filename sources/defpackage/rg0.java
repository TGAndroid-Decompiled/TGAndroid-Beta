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
public final class rg0 {
    public int a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public rg0(ou ouVar) {
        this.h = ouVar;
        zn znVar = new zn(true, true, true);
        this.d = znVar;
        zn znVar2 = new zn(true, true, true);
        this.e = znVar2;
        this.f = new zm(ouVar, 0L, 300L, n63.h);
        this.b = false;
        znVar.L = true;
        znVar.w(ul.M(18.33f));
        znVar.B = 0.6f;
        znVar.x(ul.o());
        znVar.q(false);
        znVar.setCallback(ouVar);
        znVar.N = 9999999;
        znVar2.L = true;
        znVar2.w(ul.M(14.0f));
        znVar2.q(false);
        znVar2.setCallback(ouVar);
        znVar2.N = 9999999;
        this.g = ouVar.getContext().getResources().getDrawable(2131232882).mutate();
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        Drawable drawable = (Drawable) this.g;
        ou ouVar = (ou) this.h;
        RectF rectF = ouVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        zn znVar = (zn) this.d;
        float i = znVar.i();
        zn znVar2 = (zn) this.e;
        float i2 = znVar2.i();
        TextPaint textPaint = znVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, xg4.A(1.0f, ouVar.H, f5, -ul.M(1.0f)));
        canvas.translate(0.0f, (-ul.M(4.0f)) * f4);
        float T1 = ul.T1(1.0f, 0.86f, f4) * ouVar.H;
        canvas.scale(T1, T1, 0.0f, 0.0f);
        znVar.o(0.0f, 0.0f, f, f2);
        znVar.draw(canvas);
        canvas.restore();
        float d = ((zm) this.f).d(this.b);
        canvas.save();
        canvas.translate(0.0f, ez6.B(1.0f, f4, ul.M(4.0f), (ul.M(14.0f) * f4) + ((1.0f - ouVar.H) * f5 * f4) + (-ul.M(1.0f))));
        float T12 = ul.T1(1.15f, 0.9f, f4) * ouVar.H;
        canvas.scale(T12, T12, 0.0f, 0.0f);
        znVar2.u(qo2.f(d, this.a, svb.x0(null, svb.q7, false)));
        if (d > 0.0f) {
            if (this.c != textPaint.getColor()) {
                int color = textPaint.getColor();
                this.c = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            drawable.setAlpha((int) (d * 255.0f));
            drawable.setBounds(0, ((int) (f2 - ul.M(16.0f))) / 2, ul.M(16.0f), ((int) (ul.M(16.0f) + f2)) / 2);
            drawable.draw(canvas);
        }
        znVar2.o(ul.M(20.0f) * d, 0.0f, f, f2);
        znVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - ul.M(12.0f), 0.0f, f, f2);
        ouVar.s0.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap b(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int w0 = svb.w0(svb.d6, (nvb) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (w0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = w0;
                canvas.drawColor(w0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = w0;
            ((Canvas) this.e).drawColor(w0);
            ((Canvas) this.e).drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
        }
        return (Bitmap) this.d;
    }

    public rg0(nvb nvbVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = nvbVar;
    }
}
