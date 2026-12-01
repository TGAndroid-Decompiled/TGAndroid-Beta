package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class ci4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final gi4 h;

    public ci4(gi4 gi4Var, int i, CharSequence charSequence, boolean z) {
        this.h = gi4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        gi4 gi4Var = this.h;
        int ceil = (int) Math.ceil(lj5.h(charSequence, gi4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = gi4Var.K.u(this.a);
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
            i2 = gl.M(-2.0f) + gl.M(10.0f) + Math.max(gl.M(7.333f), (int) Math.ceil(gi4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && gi4Var.n) {
                i3 = gl.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(gl.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = zw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = a87.A5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
