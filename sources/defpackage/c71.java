package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class c71 extends ReplacementSpan {
    public final f6c a;
    public final y2c c;
    public final Runnable d;
    public v61 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public c71(String str, Runnable runnable, f6c f6cVar) {
        this.a = f6cVar;
        this.d = runnable;
        this.c = new y2c(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, f6c f6cVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        c71 c71Var = new c71(str, runnable, f6cVar);
        spannableString.setSpan(c71Var, 0, spannableString.length(), 33);
        c71Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + cm.M(14.0f));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float a;
        int u0;
        float O = cm.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = cm.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        v61 v61Var = this.e;
        if (v61Var == null) {
            a = 1.0f;
        } else {
            a = v61Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = j6c.u0(j6c.xi, this.a);
        }
        int i6 = u0;
        int p1 = j6c.p1(this.h, i6);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + cm.M(7.0f), f2, 1.0f, i6, canvas);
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
