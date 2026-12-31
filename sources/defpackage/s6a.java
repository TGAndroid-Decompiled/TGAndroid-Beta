package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class s6a extends ah0 {
    public final xg2 s;
    public qjd w;
    public final TextPaint x;
    public final d5a y;

    public s6a(Context context, wue wueVar) {
        super(context, wueVar);
        TextPaint textPaint = new TextPaint();
        this.x = textPaint;
        this.y = new d5a(this, (byte) 3);
        textPaint.setTextSize(pm.M(20.0f));
        this.f.setVisibility(8);
        this.c.setVisibility(8);
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.s = xg2Var;
        xg2Var.b(ave.v5, ave.d7, ave.w5);
        xg2Var.setDrawUnchecked(true);
        xg2Var.setDrawBackgroundAsArc(10);
        addView(xg2Var);
        xg2Var.a(false, false);
        xg2Var.setLayoutParams(g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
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
        xg2 xg2Var = this.s;
        if (xg2Var.getVisibility() == 0) {
            xg2Var.a(z, z2);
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
        boolean z = rf6.a0;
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
        this.d.setLayoutParams(g2i.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = rf6.a0;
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
        this.e.setLayoutParams(g2i.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        boolean z3 = rf6.a0;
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
        this.f.setLayoutParams(g2i.d(22, 22.0f, i6, f5, 0.0f, f6, 0.0f));
    }

    public final void f() {
        qjd qjdVar = this.w;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence p = wx3.p(rf6.E0(qjdVar.iso2), this.x.getFontMetricsInt(), 0, this.y);
        if (p != null) {
            spannableStringBuilder.append(p).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new r6a(16), p.length(), p.length() + 1, 0);
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new r6a(34), 0, 1, 0);
        }
        String i0 = rf6.i0(2131750439, qjdVar.iso2);
        if (TextUtils.isEmpty(i0)) {
            i0 = qjdVar.default_name;
        }
        spannableStringBuilder.append((CharSequence) i0);
        this.d.k(spannableStringBuilder);
    }

    public qjd getCountry() {
        return this.w;
    }

    @Override
    public int getFullHeight() {
        return 44;
    }
}
