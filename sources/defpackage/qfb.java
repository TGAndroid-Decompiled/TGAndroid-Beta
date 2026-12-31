package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class qfb extends View {
    public final TextPaint a;
    public final pfb b;
    public CharSequence c;
    public Runnable d;
    public boolean e;
    public boolean f;
    public CharSequence h;
    public StaticLayout n;

    public qfb(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = new pfb(this, textPaint);
    }

    public final int a() {
        int i;
        if (this.e) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            if (getWidth() > 0) {
                i = b().getHeight();
            } else {
                i = 0;
            }
            return paddingBottom + i;
        }
        return getPaddingBottom() + getPaddingTop() + ((int) Math.ceil(this.b.B.a()));
    }

    public final StaticLayout b() {
        int max = Math.max(1, (getWidth() - getPaddingLeft()) - getPaddingRight());
        CharSequence charSequence = this.h;
        if (charSequence == null) {
            charSequence = "";
        }
        StaticLayout staticLayout = this.n;
        if (staticLayout == null || staticLayout.getText() != charSequence || this.n.getWidth() != max) {
            this.n = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.a, max).build();
        }
        return this.n;
    }

    public final void c(CharSequence charSequence, int i, int i2, int i3, int i4, boolean z) {
        boolean z2;
        int i5;
        this.h = charSequence;
        CharSequence charSequence2 = this.c;
        if (charSequence2 != null && i2 >= 0 && i4 > i2 && i4 <= charSequence2.length()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = !z2;
        if (!this.e) {
            try {
                if (z2) {
                    this.b.j(charSequence, i, this.c.subSequence(i2, i4), Math.max(i2, Math.min(i3, i4)) - i2, z);
                } else {
                    pfb pfbVar = this.b;
                    pfbVar.getClass();
                    pfbVar.j(charSequence, charSequence.length(), null, 0, z);
                }
            } catch (Exception e) {
                qe4.g(e, true);
                this.e = true;
                this.n = null;
            }
        }
        try {
            i5 = a();
        } catch (Exception unused) {
            i5 = -1;
        }
        if (getMeasuredHeight() == 0 || i5 != getMeasuredHeight()) {
            requestLayout();
        }
        invalidate();
    }

    public final void d(aa6 aa6Var) {
        float lineSpacingExtra = aa6Var.getLineSpacingExtra();
        float lineSpacingMultiplier = aa6Var.getLineSpacingMultiplier();
        pfb pfbVar = this.b;
        pfbVar.m = lineSpacingExtra;
        pfbVar.n = lineSpacingMultiplier;
        if (Build.VERSION.SDK_INT >= 28) {
            pfbVar.o = aa6Var.isFallbackLineSpacing();
        }
        this.a.setLetterSpacing(aa6Var.getLetterSpacing());
    }

    public TextPaint getPaint() {
        return this.a;
    }

    public CharSequence getText() {
        return this.b.q;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            pfb pfbVar = this.b;
            View view = pfbVar.a;
            StaticLayout staticLayout = pfbVar.r;
            if (staticLayout != null) {
                pfbVar.C = pn.update(0, view, pfbVar.C, staticLayout);
            }
            StaticLayout staticLayout2 = pfbVar.u;
            if (staticLayout2 != null) {
                pfbVar.D = pn.update(0, view, pfbVar.D, staticLayout2);
            }
        } catch (Exception e) {
            qe4.g(e, true);
            this.e = true;
            this.n = null;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            pfb pfbVar = this.b;
            pfbVar.e.b = -1L;
            View view = pfbVar.a;
            pn.release(view, pfbVar.C);
            pn.release(view, pfbVar.D);
            pfbVar.D = null;
            pfbVar.C = null;
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfb.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int paddingTop;
        int size = View.MeasureSpec.getSize(i);
        if (!this.e) {
            try {
                this.b.k((size - getPaddingLeft()) - getPaddingRight());
            } catch (Exception e) {
                qe4.g(e, true);
                this.e = true;
                this.n = null;
            }
        }
        try {
            paddingTop = a();
        } catch (Exception e2) {
            qe4.g(e2, true);
            paddingTop = getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, paddingTop);
    }

    public void setLinkColor(int i) {
        this.a.linkColor = i;
    }

    public void setOnSettled(Runnable runnable) {
        this.d = runnable;
    }

    public void setOriginal(CharSequence charSequence) {
        this.c = charSequence;
    }

    public void setTextColor(int i) {
        TextPaint textPaint = this.a;
        textPaint.setColor(i);
        textPaint.linkColor = i;
        this.b.e.g(ave.q1(0.03f, i), ave.q1(0.175f, i), ave.q1(0.2f, i), ave.q1(0.45f, i));
        invalidate();
    }

    public void setUntranslatedAlpha(float f) {
        this.b.k = f;
    }
}
