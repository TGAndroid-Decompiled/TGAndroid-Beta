package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class s61 extends ReplacementSpan {
    public final wie a;
    public final qfe c;
    public final Runnable d;
    public l61 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public s61(String str, Runnable runnable, wie wieVar) {
        this.a = wieVar;
        this.d = runnable;
        this.c = new qfe(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, wie wieVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        s61 s61Var = new s61(str, runnable, wieVar);
        spannableString.setSpan(s61Var, 0, spannableString.length(), 33);
        s61Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + nm.M(14.0f));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float a;
        int u0;
        float O = nm.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = nm.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        l61 l61Var = this.e;
        if (l61Var == null) {
            a = 1.0f;
        } else {
            a = l61Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = aje.u0(aje.xi, this.a);
        }
        int i6 = u0;
        int q1 = aje.q1(this.h, i6);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + nm.M(7.0f), f2, 1.0f, i6, canvas);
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
