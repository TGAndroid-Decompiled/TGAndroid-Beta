package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class a81 extends ReplacementSpan {
    public final z6c a;
    public final t3c c;
    public final Runnable d;
    public t71 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public a81(String str, Runnable runnable, z6c z6cVar) {
        this.a = z6cVar;
        this.d = runnable;
        this.c = new t3c(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, z6c z6cVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        a81 a81Var = new a81(str, runnable, z6cVar);
        spannableString.setSpan(a81Var, 0, spannableString.length(), 33);
        a81Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + cn.M(14.0f));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float a;
        int u0;
        float O = cn.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = cn.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        t71 t71Var = this.e;
        if (t71Var == null) {
            a = 1.0f;
        } else {
            a = t71Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = d7c.u0(d7c.xi, this.a);
        }
        int i6 = u0;
        int q1 = d7c.q1(this.h, i6);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + cn.M(7.0f), f2, 1.0f, i6, canvas);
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
