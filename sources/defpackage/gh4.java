package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class gh4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final kh4 h;

    public gh4(kh4 kh4Var, int i, CharSequence charSequence, boolean z) {
        this.h = kh4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        kh4 kh4Var = this.h;
        int ceil = (int) Math.ceil(ei5.h(charSequence, kh4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = kh4Var.K.m(this.a);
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
            i2 = hm.L(-2.0f) + hm.L(10.0f) + Math.max(hm.L(7.333f), (int) Math.ceil(kh4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && kh4Var.n) {
                i3 = hm.L(12.333f);
            }
            i2 = i3;
        }
        return Math.max(hm.L(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = uw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = s67.A5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
