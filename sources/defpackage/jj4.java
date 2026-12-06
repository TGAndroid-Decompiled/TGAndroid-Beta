package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class jj4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final nj4 h;

    public jj4(nj4 nj4Var, int i, CharSequence charSequence, boolean z) {
        this.h = nj4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        nj4 nj4Var = this.h;
        int ceil = (int) Math.ceil(uk5.h(charSequence, nj4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = nj4Var.K.A(this.a);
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
            i2 = ul.M(-2.0f) + ul.M(10.0f) + Math.max(ul.M(7.333f), (int) Math.ceil(nj4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && nj4Var.n) {
                i3 = ul.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(ul.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = yx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = k97.C5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
