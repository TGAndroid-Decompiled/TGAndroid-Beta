package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class a51 extends ReplacementSpan {
    public final kqb a;
    public final Paint b = new Paint(1);
    public final enb c;
    public final Runnable d;
    public w41 e;
    public Integer f;

    public a51(String str, Runnable runnable, kqb kqbVar) {
        this.a = kqbVar;
        this.d = runnable;
        this.c = new enb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, kqb kqbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        a51 a51Var = new a51(str, runnable, kqbVar);
        spannableString.setSpan(a51Var, 0, spannableString.length(), 33);
        a51Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + gl.M(14.0f));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float a;
        int v0;
        float O = gl.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = gl.P;
        float f3 = O / 2.0f;
        rectF.set(f, f2 - f3, a() + f, f2 + f3);
        w41 w41Var = this.e;
        if (w41Var == null) {
            a = 1.0f;
        } else {
            a = w41Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = pqb.v0(pqb.Fi, this.a);
        }
        int i6 = v0;
        int p1 = pqb.p1(0.15f, i6);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        this.c.c(f + gl.M(7.0f), f2, 1.0f, i6, canvas);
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
