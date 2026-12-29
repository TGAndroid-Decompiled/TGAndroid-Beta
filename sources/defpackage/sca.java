package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class sca extends gh0 {
    public final ki2 s;
    public nbd w;
    public final TextPaint x;
    public final l8a y;

    public sca(Context context, ule uleVar) {
        super(context, uleVar);
        int i;
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new l8a(this, (byte) 6);
        textPaint.setTextSize(nm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.s = ki2Var;
        ki2Var.b(yle.v5, yle.d7, yle.w5);
        ki2Var.setDrawUnchecked(true);
        ki2Var.setDrawBackgroundAsArc(10);
        addView(ki2Var);
        ki2Var.a(false, false);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ki2Var.setLayoutParams(euh.d(24, 24.0f, i | 16, 13.0f, 0.0f, 14.0f, 0.0f));
    }

    @Override
    public final int a() {
        return 22;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.s;
        if (ki2Var.getVisibility() == 0) {
            ki2Var.a(z, z2);
        }
    }

    @Override
    public final void d() {
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z = fj6.a0;
        int i3 = 3;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i4 = i | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = 52.0f;
        }
        if (z) {
            f2 = 52.0f;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(euh.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = fj6.a0;
        if (z2) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i5 = i2 | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = 52.0f;
        }
        if (z2) {
            f4 = 52.0f;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(euh.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        boolean z3 = fj6.a0;
        if (z3) {
            i3 = 5;
        }
        int i6 = i3 | 16;
        if (z3) {
            f5 = 15.0f;
        } else {
            f5 = 20.0f;
        }
        if (z3) {
            f6 = 20.0f;
        } else {
            f6 = 15.0f;
        }
        this.f.setLayoutParams(euh.d(22, 22.0f, i6, f5, 0.0f, f6, 0.0f));
    }

    public final void f() {
        nbd nbdVar = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = oz3.p(fj6.E0(nbdVar.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new rca(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new rca(34), 0, 1, 0);
        }
        String i0 = fj6.i0(2131750439, nbdVar.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = nbdVar.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public nbd getCountry() {
        return this.w;
    }

    @Override
    public int getFullHeight() {
        return 44;
    }
}
