package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class oo4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final so4 h;

    public oo4(so4 so4Var, int i, CharSequence charSequence, boolean z) {
        this.h = so4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        so4 so4Var = this.h;
        int ceil = (int) Math.ceil(ns5.h(charSequence, so4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = so4Var.N.r(this.a);
            if (i < 0) {
                i = 0;
            }
            if (z) {
                this.d = i;
            }
        } else {
            i = this.d;
        }
        if (i > 0) {
            i2 = an.M(-2.0f) + an.M(10.0f) + Math.max(an.M(7.333f), (int) Math.ceil(so4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && so4Var.n) {
                i3 = an.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(an.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = p24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = vh7.O5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
