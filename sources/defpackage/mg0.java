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
public final class mg0 {
    public int a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public mg0(ju juVar) {
        this.h = juVar;
        un unVar = new un(true, true, true);
        this.d = unVar;
        un unVar2 = new un(true, true, true);
        this.e = unVar2;
        this.f = new um(juVar, 0L, 300L, j63.h);
        this.b = false;
        unVar.L = true;
        unVar.w(pl.M(18.33f));
        unVar.B = 0.6f;
        unVar.x(pl.o());
        unVar.q(false);
        unVar.setCallback(juVar);
        unVar.N = 9999999;
        unVar2.L = true;
        unVar2.w(pl.M(14.0f));
        unVar2.q(false);
        unVar2.setCallback(juVar);
        unVar2.N = 9999999;
        this.g = juVar.getContext().getResources().getDrawable(2131232882).mutate();
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        Drawable drawable = (Drawable) this.g;
        ju juVar = (ju) this.h;
        RectF rectF = juVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        un unVar = (un) this.d;
        float i = unVar.i();
        un unVar2 = (un) this.e;
        float i2 = unVar2.i();
        TextPaint textPaint = unVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, tg4.A(1.0f, juVar.H, f5, -pl.M(1.0f)));
        canvas.translate(0.0f, (-pl.M(4.0f)) * f4);
        float T1 = pl.T1(1.0f, 0.86f, f4) * juVar.H;
        canvas.scale(T1, T1, 0.0f, 0.0f);
        unVar.o(0.0f, 0.0f, f, f2);
        unVar.draw(canvas);
        canvas.restore();
        float d = ((um) this.f).d(this.b);
        canvas.save();
        canvas.translate(0.0f, wx6.B(1.0f, f4, pl.M(4.0f), (pl.M(14.0f) * f4) + ((1.0f - juVar.H) * f5 * f4) + (-pl.M(1.0f))));
        float T12 = pl.T1(1.15f, 0.9f, f4) * juVar.H;
        canvas.scale(T12, T12, 0.0f, 0.0f);
        unVar2.u(mo2.f(d, this.a, lvb.w0(null, lvb.q7, false)));
        if (d > 0.0f) {
            if (this.c != textPaint.getColor()) {
                int color = textPaint.getColor();
                this.c = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            drawable.setAlpha((int) (d * 255.0f));
            drawable.setBounds(0, ((int) (f2 - pl.M(16.0f))) / 2, pl.M(16.0f), ((int) (pl.M(16.0f) + f2)) / 2);
            drawable.draw(canvas);
        }
        unVar2.o(pl.M(20.0f) * d, 0.0f, f, f2);
        unVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - pl.M(12.0f), 0.0f, f, f2);
        juVar.s0.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap b(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int v0 = lvb.v0(lvb.d6, (hvb) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (v0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = v0;
                canvas.drawColor(v0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = v0;
            ((Canvas) this.e).drawColor(v0);
            ((Canvas) this.e).drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
        }
        return (Bitmap) this.d;
    }

    public mg0(hvb hvbVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = hvbVar;
    }
}
