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
public final class g89 {
    public final fw3 a;
    public final int b;
    public final int c;
    public final int d;
    public final k89 e;
    public final TextPaint f;
    public RectF g;

    public g89(fw3 fw3Var, Layout layout, Spanned spanned, k89 k89Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.a = fw3Var;
        this.e = k89Var;
        this.f = layout.getPaint();
        k89Var.c = spanned.getSpanStart(k89Var);
        boolean z4 = k89Var.a;
        int spanEnd = spanned.getSpanEnd(k89Var);
        k89Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(k89Var.d) != '\n' && spanned.charAt(k89Var.d - 1) == '\n') {
            k89Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(k89Var.c);
        int lineForOffset2 = layout.getLineForOffset(k89Var.d);
        if (lineForOffset2 - lineForOffset < 1) {
            z = true;
        } else {
            z = false;
        }
        k89Var.f = z;
        if (lineForOffset <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        k89Var.h = z2;
        if (lineForOffset2 + 1 >= layout.getLineCount()) {
            z3 = true;
        } else {
            z3 = false;
        }
        k89Var.n = z3;
        if (z4) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (k89Var.f) {
                i4 = 0;
            } else {
                if (k89Var.h) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
                i4 = i3 + 3;
            }
            this.b = pl.M(3 - i4) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (k89Var.f) {
                i6 = 0;
            } else {
                if (k89Var.n) {
                    i5 = 2;
                } else {
                    i5 = 0;
                }
                i6 = i5 + 3;
            }
            this.c = lineBottom - pl.M(2 - i6);
        } else {
            int lineTop2 = layout.getLineTop(lineForOffset);
            if (k89Var.f) {
                i = 1;
            } else {
                i = 2;
            }
            this.b = pl.M(3 - i) + lineTop2;
            int lineBottom2 = layout.getLineBottom(lineForOffset2);
            if (k89Var.f) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            this.c = lineBottom2 - pl.M(2 - i2);
        }
        k89Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                k89Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z4 && fw3Var != null && k89Var.K == null) {
            k89Var.K = new bf4(fw3Var);
        }
    }

    public final void a(Canvas canvas, int i, int i2) {
        int M;
        int i3;
        Path path;
        Path path2;
        Path path3;
        int i4;
        float f;
        Path path4;
        Path path5;
        Path path6;
        k89 k89Var = this.e;
        int i5 = k89Var.J;
        float[] fArr = k89Var.E;
        boolean z = k89Var.a;
        Paint paint = k89Var.y;
        Paint paint2 = k89Var.G;
        float[] fArr2 = k89Var.H;
        Drawable drawable = k89Var.x;
        if (i5 != i2) {
            k89Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(mo2.o(i2, 30));
        }
        if (z) {
            M = i;
        } else {
            M = pl.M(32.0f) + this.d;
        }
        if (M >= i * 0.95d) {
            i3 = i;
        } else {
            i3 = M;
        }
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = pl.P;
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
        float M2 = pl.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = k89Var.F;
        path.rewind();
        path2 = k89Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = k89Var.F;
        canvas.drawPath(path3, paint);
        if (z && this.a != null && k89Var.K != null) {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = pl.M(3.333f);
            i4 = i8;
            f = f2;
            k89Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, k89Var.e, b());
        } else {
            i4 = i8;
            f = f2;
        }
        rectF.set(-pl.M(3.0f), f, 0.0f, f4);
        float M4 = pl.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = k89Var.I;
        path4.rewind();
        path5 = k89Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = k89Var.I;
        canvas.drawPath(path6, paint2);
        if (!k89Var.r) {
            int intrinsicHeight = (int) (((i6 + i4) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > pl.M(8.0f) + i6) {
                intrinsicHeight = pl.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - pl.M(4.0f), intrinsicHeight, i7 - pl.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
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
