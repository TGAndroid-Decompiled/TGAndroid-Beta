package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class i61 extends ReplacementSpan {
    public final iwb a;
    public final dtb c;
    public final Runnable d;
    public e61 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public i61(String str, Runnable runnable, iwb iwbVar) {
        this.a = iwbVar;
        this.d = runnable;
        this.c = new dtb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, iwb iwbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        i61 i61Var = new i61(str, runnable, iwbVar);
        spannableString.setSpan(i61Var, 0, spannableString.length(), 33);
        i61Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + bm.M(14.0f));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float a;
        int w0;
        float O = bm.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = bm.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        e61 e61Var = this.e;
        if (e61Var == null) {
            a = 1.0f;
        } else {
            a = e61Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            w0 = num.intValue();
        } else {
            w0 = nwb.w0(nwb.Di, this.a);
        }
        int i6 = w0;
        int r1 = nwb.r1(this.h, i6);
        Paint paint2 = this.b;
        paint2.setColor(r1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + bm.M(7.0f), f2, 1.0f, i6, canvas);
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
