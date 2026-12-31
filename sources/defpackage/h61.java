package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class h61 extends ReplacementSpan {
    public final wue a;
    public final ore c;
    public final Runnable d;
    public a61 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public h61(String str, Runnable runnable, wue wueVar) {
        this.a = wueVar;
        this.d = runnable;
        this.c = new ore(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, wue wueVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        h61 h61Var = new h61(str, runnable, wueVar);
        spannableString.setSpan(h61Var, 0, spannableString.length(), 33);
        h61Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + pm.M(14.0f));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float a;
        int u0;
        float O = pm.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = pm.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        a61 a61Var = this.e;
        if (a61Var == null) {
            a = 1.0f;
        } else {
            a = a61Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = ave.u0(ave.xi, this.a);
        }
        int i6 = u0;
        int q1 = ave.q1(this.h, i6);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + pm.M(7.0f), f2, 1.0f, i6, canvas);
        canvas.restore();
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return a() + this.n;
    }
}
