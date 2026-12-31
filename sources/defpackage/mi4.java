package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class mi4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final qi4 h;

    public mi4(qi4 qi4Var, int i, CharSequence charSequence, boolean z) {
        this.h = qi4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        qi4 qi4Var = this.h;
        int ceil = (int) Math.ceil(wj5.h(charSequence, qi4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = qi4Var.N.u0(this.a);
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
            i2 = pm.M(-2.0f) + pm.M(10.0f) + Math.max(pm.M(7.333f), (int) Math.ceil(qi4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && qi4Var.n) {
                i3 = pm.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(pm.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = z77.Q5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
