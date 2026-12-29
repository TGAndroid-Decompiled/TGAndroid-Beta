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
public final class ub9 {
    public final sx3 a;
    public final int b;
    public final int c;
    public final int d;
    public final yb9 e;
    public final TextPaint f;
    public RectF g;

    public ub9(sx3 sx3Var, Layout layout, Spanned spanned, yb9 yb9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.a = sx3Var;
        this.e = yb9Var;
        this.f = layout.getPaint();
        yb9Var.c = spanned.getSpanStart(yb9Var);
        boolean z4 = yb9Var.a;
        int spanEnd = spanned.getSpanEnd(yb9Var);
        yb9Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(yb9Var.d) != '\n' && spanned.charAt(yb9Var.d - 1) == '\n') {
            yb9Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(yb9Var.c);
        int lineForOffset2 = layout.getLineForOffset(yb9Var.d);
        if (lineForOffset2 - lineForOffset < 1) {
            z = true;
        } else {
            z = false;
        }
        yb9Var.f = z;
        if (lineForOffset <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        yb9Var.h = z2;
        if (lineForOffset2 + 1 >= layout.getLineCount()) {
            z3 = true;
        } else {
            z3 = false;
        }
        yb9Var.n = z3;
        if (z4) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (yb9Var.f) {
                i4 = 0;
            } else {
                if (yb9Var.h) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
                i4 = i3 + 3;
            }
            this.b = nm.M(3 - i4) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (yb9Var.f) {
                i6 = 0;
            } else {
                if (yb9Var.n) {
                    i5 = 2;
                } else {
                    i5 = 0;
                }
                i6 = i5 + 3;
            }
            this.c = lineBottom - nm.M(2 - i6);
        } else {
            int lineTop2 = layout.getLineTop(lineForOffset);
            if (yb9Var.f) {
                i = 1;
            } else {
                i = 2;
            }
            this.b = nm.M(3 - i) + lineTop2;
            int lineBottom2 = layout.getLineBottom(lineForOffset2);
            if (yb9Var.f) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            this.c = lineBottom2 - nm.M(2 - i2);
        }
        yb9Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                yb9Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z4 && sx3Var != null && yb9Var.N == null) {
            yb9Var.N = new rg4(sx3Var);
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
        yb9 yb9Var = this.e;
        int i5 = yb9Var.M;
        float[] fArr = yb9Var.H;
        boolean z = yb9Var.a;
        Paint paint = yb9Var.y;
        Paint paint2 = yb9Var.J;
        float[] fArr2 = yb9Var.K;
        Drawable drawable = yb9Var.x;
        if (i5 != i2) {
            yb9Var.M = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(so2.p(i2, 30));
        }
        if (z) {
            M = i;
        } else {
            M = nm.M(32.0f) + this.d;
        }
        if (M >= i * 0.95d) {
            i3 = i;
        } else {
            i3 = M;
        }
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = nm.P;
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
        float M2 = nm.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = yb9Var.I;
        path.rewind();
        path2 = yb9Var.I;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = yb9Var.I;
        canvas.drawPath(path3, paint);
        if (z && this.a != null && yb9Var.N != null) {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = nm.M(3.333f);
            i4 = i8;
            f = f2;
            yb9Var.N.c(canvas, this.g, i7 - M3, i8 - M3, i2, yb9Var.e, b());
        } else {
            i4 = i8;
            f = f2;
        }
        rectF.set(-nm.M(3.0f), f, 0.0f, f4);
        float M4 = nm.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = yb9Var.L;
        path4.rewind();
        path5 = yb9Var.L;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = yb9Var.L;
        canvas.drawPath(path6, paint2);
        if (!yb9Var.r) {
            int intrinsicHeight = (int) (((i6 + i4) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > nm.M(8.0f) + i6) {
                intrinsicHeight = nm.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - nm.M(4.0f), intrinsicHeight, i7 - nm.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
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
