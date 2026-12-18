package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class sn4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final wn4 h;

    public sn4(wn4 wn4Var, int i, CharSequence charSequence, boolean z) {
        this.h = wn4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        wn4 wn4Var = this.h;
        int ceil = (int) Math.ceil(pr5.h(charSequence, wn4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = wn4Var.N.m(this.a);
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
            i2 = cm.M(-2.0f) + cm.M(10.0f) + Math.max(cm.M(7.333f), (int) Math.ceil(wn4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && wn4Var.n) {
                i3 = cm.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(cm.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = ug7.H5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
