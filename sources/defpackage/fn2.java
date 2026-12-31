package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.a;
public class fn2 extends ReplacementSpan {
    public int H;
    public int I;
    public final byte J;
    public float K;
    public float L;
    public float M;
    public boolean N;
    public Paint.FontMetricsInt O;
    public boolean a;
    public int b;
    public Drawable c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int h;
    public int n;
    public float r;
    public float s;
    public float w;
    public float x;
    public int y;

    public fn2(int i, Drawable drawable) {
        this.a = true;
        this.d = true;
        this.e = true;
        this.f = false;
        this.n = 0;
        this.x = 1.0f;
        this.K = 1.0f;
        this.L = 1.0f;
        this.M = 1.0f;
        this.c = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        this.J = i;
    }

    public final void a(int i) {
        boolean z;
        this.h = i;
        if (i < 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    public final void b(Paint.FontMetricsInt fontMetricsInt) {
        this.N = true;
        this.O = fontMetricsInt;
        if (fontMetricsInt != null) {
            c(Math.abs(this.O.ascent) + Math.abs(fontMetricsInt.descent));
            if (this.H == 0) {
                c(pm.M(20.0f));
            }
        }
    }

    public final void c(int i) {
        this.H = i;
        this.c.setBounds(0, 0, i, i);
    }

    public final void d(float f) {
        this.r = 0.0f;
        this.s = f;
    }

    @Override
    public void draw(android.graphics.Canvas r4, java.lang.CharSequence r5, int r6, int r7, float r8, int r9, int r10, int r11, android.graphics.Paint r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn2.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (this.N && this.O != null) {
            if (fontMetricsInt == null) {
                fontMetricsInt = new Paint.FontMetricsInt();
            }
            Paint.FontMetricsInt fontMetricsInt2 = this.O;
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
            return (int) (Math.abs(this.K) * Math.abs(this.L) * this.H);
        }
        int i3 = this.I;
        float f = this.L;
        if (i3 != 0) {
            return (int) (Math.abs(f) * this.I);
        }
        float abs = Math.abs(this.K) * Math.abs(f);
        int i4 = this.H;
        if (i4 == 0) {
            i4 = this.c.getIntrinsicWidth();
        }
        return (int) (abs * i4);
    }

    public fn2(Drawable drawable) {
        this(0, drawable);
    }

    public fn2(int i, int i2) {
        this(i2, a.b.getDrawable(i).mutate());
    }

    public fn2(int i) {
        this(i, 0);
    }
}
