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
public final class v39 {
    public final lu3 a;
    public final int b;
    public final int c;
    public final int d;
    public final z39 e;
    public final TextPaint f;
    public RectF g;

    public v39(lu3 lu3Var, Layout layout, Spanned spanned, z39 z39Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.a = lu3Var;
        this.e = z39Var;
        this.f = layout.getPaint();
        z39Var.c = spanned.getSpanStart(z39Var);
        boolean z4 = z39Var.a;
        int spanEnd = spanned.getSpanEnd(z39Var);
        z39Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(z39Var.d) != '\n' && spanned.charAt(z39Var.d - 1) == '\n') {
            z39Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(z39Var.c);
        int lineForOffset2 = layout.getLineForOffset(z39Var.d);
        if (lineForOffset2 - lineForOffset < 1) {
            z = true;
        } else {
            z = false;
        }
        z39Var.f = z;
        if (lineForOffset <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z39Var.h = z2;
        if (lineForOffset2 + 1 >= layout.getLineCount()) {
            z3 = true;
        } else {
            z3 = false;
        }
        z39Var.n = z3;
        if (z4) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (z39Var.f) {
                i4 = 0;
            } else {
                if (z39Var.h) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
                i4 = i3 + 3;
            }
            this.b = gl.M(3 - i4) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (z39Var.f) {
                i6 = 0;
            } else {
                if (z39Var.n) {
                    i5 = 2;
                } else {
                    i5 = 0;
                }
                i6 = i5 + 3;
            }
            this.c = lineBottom - gl.M(2 - i6);
        } else {
            int lineTop2 = layout.getLineTop(lineForOffset);
            if (z39Var.f) {
                i = 1;
            } else {
                i = 2;
            }
            this.b = gl.M(3 - i) + lineTop2;
            int lineBottom2 = layout.getLineBottom(lineForOffset2);
            if (z39Var.f) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            this.c = lineBottom2 - gl.M(2 - i2);
        }
        z39Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                z39Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z4 && lu3Var != null && z39Var.K == null) {
            z39Var.K = new vc4(lu3Var);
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
        z39 z39Var = this.e;
        int i5 = z39Var.J;
        float[] fArr = z39Var.E;
        boolean z = z39Var.a;
        Paint paint = z39Var.y;
        Paint paint2 = z39Var.G;
        float[] fArr2 = z39Var.H;
        Drawable drawable = z39Var.x;
        if (i5 != i2) {
            z39Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(en2.o(i2, 30));
        }
        if (z) {
            M = i;
        } else {
            M = gl.M(32.0f) + this.d;
        }
        if (M >= i * 0.95d) {
            i3 = i;
        } else {
            i3 = M;
        }
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        RectF rectF = gl.P;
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
        float M2 = gl.M(4.0f);
        fArr[5] = M2;
        fArr[4] = M2;
        fArr[3] = M2;
        fArr[2] = M2;
        path = z39Var.F;
        path.rewind();
        path2 = z39Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = z39Var.F;
        canvas.drawPath(path3, paint);
        if (z && this.a != null && z39Var.K != null) {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = gl.M(3.333f);
            i4 = i8;
            f = f2;
            z39Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, z39Var.e, b());
        } else {
            i4 = i8;
            f = f2;
        }
        rectF.set(-gl.M(3.0f), f, 0.0f, f4);
        float M4 = gl.M(4.0f);
        fArr2[7] = M4;
        fArr2[6] = M4;
        fArr2[1] = M4;
        fArr2[0] = M4;
        fArr2[5] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[2] = 0.0f;
        path4 = z39Var.I;
        path4.rewind();
        path5 = z39Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = z39Var.I;
        canvas.drawPath(path6, paint2);
        if (!z39Var.r) {
            int intrinsicHeight = (int) (((i6 + i4) - drawable.getIntrinsicHeight()) / 2.0f);
            if (intrinsicHeight > gl.M(8.0f) + i6) {
                intrinsicHeight = gl.M(4.0f) + i6;
            }
            drawable.setBounds((i7 - drawable.getIntrinsicWidth()) - gl.M(4.0f), intrinsicHeight, i7 - gl.M(4.0f), drawable.getIntrinsicHeight() + intrinsicHeight);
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
