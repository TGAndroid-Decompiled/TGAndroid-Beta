package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
public final class c49 {
    public final kv3 a;
    public final int b;
    public final int c;
    public final int d;
    public final g49 e;
    public final TextPaint f;
    public RectF g;

    public c49(kv3 kv3Var, Layout layout, Spanned spanned, g49 g49Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.a = kv3Var;
        this.e = g49Var;
        this.f = layout.getPaint();
        g49Var.c = spanned.getSpanStart(g49Var);
        boolean z4 = g49Var.a;
        int spanEnd = spanned.getSpanEnd(g49Var);
        g49Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(g49Var.d) != '\n' && spanned.charAt(g49Var.d - 1) == '\n') {
            g49Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(g49Var.c);
        int lineForOffset2 = layout.getLineForOffset(g49Var.d);
        if (lineForOffset2 - lineForOffset < 1) {
            z = true;
        } else {
            z = false;
        }
        g49Var.f = z;
        if (lineForOffset <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        g49Var.h = z2;
        if (lineForOffset2 + 1 >= layout.getLineCount()) {
            z3 = true;
        } else {
            z3 = false;
        }
        g49Var.n = z3;
        if (z4) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (g49Var.f) {
                i4 = 0;
            } else {
                if (g49Var.h) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
                i4 = i3 + 3;
            }
            this.b = hm.L(3 - i4) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (g49Var.f) {
                i6 = 0;
            } else {
                if (g49Var.n) {
                    i5 = 2;
                } else {
                    i5 = 0;
                }
                i6 = i5 + 3;
            }
            this.c = lineBottom - hm.L(2 - i6);
        } else {
            int lineTop2 = layout.getLineTop(lineForOffset);
            if (g49Var.f) {
                i = 1;
            } else {
                i = 2;
            }
            this.b = hm.L(3 - i) + lineTop2;
            int lineBottom2 = layout.getLineBottom(lineForOffset2);
            if (g49Var.f) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            this.c = lineBottom2 - hm.L(2 - i2);
        }
        g49Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                g49Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z4 && kv3Var != null && g49Var.K == null) {
            g49Var.K = new cd4(kv3Var);
        }
    }

    public final void a(Canvas canvas, int i, int i2) {
        int L;
        int i3;
        Path path;
        Path path2;
        Path path3;
        int i4;
        float f;
        Path path4;
        Path path5;
        Path path6;
        g49 g49Var = this.e;
        int i5 = g49Var.J;
        float[] fArr = g49Var.E;
        boolean z = g49Var.a;
        Paint paint = g49Var.y;
        Paint paint2 = g49Var.G;
        float[] fArr2 = g49Var.H;
        Drawable drawable = g49Var.x;
        if (i5 != i2) {
            g49Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(co2.p(i2, 30));
        }
        if (z) {
            L = i;
        } else {
            L = hm.L(32.0f) + this.d;
        }
        if (L >= i * 0.95d) {
            i3 = i;
        } else {
            i3 = L;
        }
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = hm.P;
        int i6 = this.b;
        float f2 = i6;
        float f3 = i3;
        int i7 = i3;
        int i8 = this.c;
        float f4 = i8;
        rectF.set(0.0f, f2, f3, f4);
        fArr[7] = 0.0f;
        fArr[6] = 0.0f;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        float L2 = hm.L(4.0f);
        fArr[5] = L2;
        fArr[4] = L2;
        fArr[3] = L2;
        fArr[2] = L2;
        path = g49Var.F;
        path.rewind();
        path2 = g49Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = g49Var.F;
        canvas.drawPath(path3, paint);
        if (z && this.a != null && g49Var.K != null) {
            if (this.g == null) {
                this.g = new RectF();
            }
            int L3 = hm.L(3.333f);
            i4 = i8;
            f = f2;
            g49Var.K.c(canvas, this.g, i7 - L3, i8 - L3, i2, g49Var.e, b());
        } else {
            i4 = i8;
            f = f2;
        }
        rectF.set(-hm.L(3.0f), f, 0.0f, f4);
        float L4 = hm.L(4.0f);
        fArr2[7] = L4;
        fArr2[6] = L4;
        fArr2[1] = L4;
        fArr2[0] = L4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = g49Var.I;
        path4.rewind();
        path5 = g49Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = g49Var.I;
        canvas.drawPath(path6, paint2);
        if (!g49Var.r) {
            int intrinsicHeight = (int) (((i6 + i4) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > hm.L(8.0f) + i6) {
                intrinsicHeight = hm.L(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - hm.L(4.0f), intrinsicHeight, i7 - hm.L(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.setAlpha(255);
            drawable.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean b() {
        if (this.e.a && this.c - this.b > this.f.getTextSize() * 1.3f * 3.0f) {
            return true;
        }
        return false;
    }
}
