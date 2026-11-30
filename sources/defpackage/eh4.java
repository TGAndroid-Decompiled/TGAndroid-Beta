package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class eh4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final ih4 h;

    public eh4(ih4 ih4Var, int i, CharSequence charSequence, boolean z) {
        this.h = ih4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        ih4 ih4Var = this.h;
        int ceil = (int) Math.ceil(ni5.h(charSequence, ih4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = ih4Var.K.p(this.a);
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
            i2 = hl.M(-2.0f) + hl.M(10.0f) + Math.max(hl.M(7.333f), (int) Math.ceil(ih4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && ih4Var.n) {
                i3 = hl.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(hl.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = bw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = a77.A5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
