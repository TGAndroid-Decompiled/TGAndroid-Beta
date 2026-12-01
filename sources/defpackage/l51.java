package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class l51 extends ReplacementSpan {
    public final ysb a;
    public final Paint b = new Paint(1);
    public final spb c;
    public final Runnable d;
    public h51 e;
    public Integer f;

    public l51(String str, Runnable runnable, ysb ysbVar) {
        this.a = ysbVar;
        this.d = runnable;
        this.c = new spb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, ysb ysbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        l51 l51Var = new l51(str, runnable, ysbVar);
        spannableString.setSpan(l51Var, 0, spannableString.length(), 33);
        l51Var.f = num;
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
        h51 h51Var = this.e;
        if (h51Var == null) {
            a = 1.0f;
        } else {
            a = h51Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = ctb.v0(ctb.Fi, this.a);
        }
        int i6 = v0;
        int p1 = ctb.p1(0.15f, i6);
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
