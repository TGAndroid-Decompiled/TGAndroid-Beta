package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import android.view.View;
public final class do6 extends ReplacementSpan {
    public final int a;
    public View b;
    public final ao6 c;
    public final int d;
    public float e;
    public float f;
    public float h;
    public boolean n;
    public boolean r;

    public do6(View view, int i, int i2, z6c z6cVar) {
        this.e = 1.0f;
        this.f = -1.0f;
        this.h = 1.0f;
        this.n = false;
        this.b = view;
        this.a = i;
        this.d = i2;
        ao6 ao6Var = new ao6(z6cVar);
        this.c = ao6Var;
        ao6Var.k(4.0f);
    }

    public final void a(int i, int i2) {
        this.r = false;
        Integer valueOf = Integer.valueOf(i);
        ao6 ao6Var = this.c;
        ao6Var.o = valueOf;
        ao6Var.p = Integer.valueOf(i2);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int alpha;
        View view;
        boolean z = this.n;
        int i6 = this.a;
        if (z && (view = this.b) != null && view.getMeasuredWidth() > 0) {
            i6 = ((this.b.getMeasuredWidth() - this.b.getPaddingLeft()) - this.b.getPaddingRight()) - i6;
        }
        float f2 = this.f;
        int i7 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        ao6 ao6Var = this.c;
        if (i7 > 0) {
            float f3 = (i3 + i5) / 2.0f;
            int i8 = (int) f;
            float f4 = f2 / 2.0f;
            ao6Var.setBounds(i8, (int) (f3 - f4), i6 + i8, (int) (f4 + f3));
        } else {
            int i9 = (int) f;
            float z2 = pl4.z(1.0f, this.e, jz6.z(2.0f, i5, i3) / 2.0f, i3);
            float f5 = this.d;
            ao6Var.setBounds(i9, (int) (z2 + f5), i6 + i9, (int) (((i5 - cn.M(2.0f)) - ((1.0f - this.e) * (jz6.z(2.0f, i5, i3) / 2.0f))) + f5));
        }
        if (this.r && paint != null) {
            int color = paint.getColor();
            ao6Var.g(d7c.q1(0.1f, color), d7c.q1(0.25f, color));
        }
        if (paint == null) {
            alpha = 255;
        } else {
            alpha = paint.getAlpha();
        }
        ao6Var.setAlpha((int) (alpha * this.h));
        ao6Var.draw(canvas);
        View view2 = this.b;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        View view;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = (int) fontMetrics.ascent;
            fontMetricsInt.bottom = (int) fontMetrics.bottom;
            fontMetricsInt.descent = (int) fontMetrics.descent;
            fontMetricsInt.leading = (int) fontMetrics.leading;
            fontMetricsInt.top = (int) fontMetrics.top;
        }
        boolean z = this.r;
        ao6 ao6Var = this.c;
        if (z || (ao6Var.o == null && ao6Var.p == null)) {
            this.r = true;
            int color = paint.getColor();
            ao6Var.g(d7c.q1(0.1f, color), d7c.q1(0.25f, color));
        }
        boolean z2 = this.n;
        int i3 = this.a;
        if (z2 && (view = this.b) != null && view.getMeasuredWidth() > 0) {
            return ((this.b.getMeasuredWidth() - this.b.getPaddingLeft()) - this.b.getPaddingRight()) - i3;
        }
        return i3;
    }

    public do6(int i, View view) {
        this(view, i, cn.M(2.0f), null);
    }
}
