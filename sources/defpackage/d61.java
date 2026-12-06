package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class d61 extends ReplacementSpan {
    public final nvb a;
    public final Paint b = new Paint(1);
    public final hsb c;
    public final Runnable d;
    public z51 e;
    public Integer f;

    public d61(String str, Runnable runnable, nvb nvbVar) {
        this.a = nvbVar;
        this.d = runnable;
        this.c = new hsb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, nvb nvbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        d61 d61Var = new d61(str, runnable, nvbVar);
        spannableString.setSpan(d61Var, 0, spannableString.length(), 33);
        d61Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + ul.M(14.0f));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float a;
        int w0;
        float O = ul.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = ul.P;
        float f3 = O / 2.0f;
        rectF.set(f, f2 - f3, a() + f, f2 + f3);
        z51 z51Var = this.e;
        if (z51Var == null) {
            a = 1.0f;
        } else {
            a = z51Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            w0 = num.intValue();
        } else {
            w0 = svb.w0(svb.Di, this.a);
        }
        int i6 = w0;
        int r1 = svb.r1(0.15f, i6);
        Paint paint2 = this.b;
        paint2.setColor(r1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        this.c.c(f + ul.M(7.0f), f2, 1.0f, i6, canvas);
        canvas.restore();
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return a();
    }
}
