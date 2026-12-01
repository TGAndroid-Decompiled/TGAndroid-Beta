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
public final class a69 {
    public final jv3 a;
    public final int b;
    public final int c;
    public final int d;
    public final e69 e;
    public final TextPaint f;
    public RectF g;

    public a69(jv3 jv3Var, Layout layout, Spanned spanned, e69 e69Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.a = jv3Var;
        this.e = e69Var;
        this.f = layout.getPaint();
        e69Var.c = spanned.getSpanStart(e69Var);
        boolean z4 = e69Var.a;
        int spanEnd = spanned.getSpanEnd(e69Var);
        e69Var.d = spanEnd;
        if (spanEnd - 1 >= 0 && spanEnd < spanned.length() && spanned.charAt(e69Var.d) != '\n' && spanned.charAt(e69Var.d - 1) == '\n') {
            e69Var.d--;
        }
        int lineForOffset = layout.getLineForOffset(e69Var.c);
        int lineForOffset2 = layout.getLineForOffset(e69Var.d);
        if (lineForOffset2 - lineForOffset < 1) {
            z = true;
        } else {
            z = false;
        }
        e69Var.f = z;
        if (lineForOffset <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        e69Var.h = z2;
        if (lineForOffset2 + 1 >= layout.getLineCount()) {
            z3 = true;
        } else {
            z3 = false;
        }
        e69Var.n = z3;
        if (z4) {
            int lineTop = layout.getLineTop(lineForOffset);
            if (e69Var.f) {
                i4 = 0;
            } else {
                if (e69Var.h) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
                i4 = i3 + 3;
            }
            this.b = gl.M(3 - i4) + lineTop;
            int lineBottom = layout.getLineBottom(lineForOffset2);
            if (e69Var.f) {
                i6 = 0;
            } else {
                if (e69Var.n) {
                    i5 = 2;
                } else {
                    i5 = 0;
                }
                i6 = i5 + 3;
            }
            this.c = lineBottom - gl.M(2 - i6);
        } else {
            int lineTop2 = layout.getLineTop(lineForOffset);
            if (e69Var.f) {
                i = 1;
            } else {
                i = 2;
            }
            this.b = gl.M(3 - i) + lineTop2;
            int lineBottom2 = layout.getLineBottom(lineForOffset2);
            if (e69Var.f) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            this.c = lineBottom2 - gl.M(2 - i2);
        }
        e69Var.r = false;
        float f = 0.0f;
        while (lineForOffset <= lineForOffset2) {
            f = Math.max(f, layout.getLineRight(lineForOffset));
            if (layout.getLineLeft(lineForOffset) > 0.0f) {
                e69Var.r = true;
            }
            lineForOffset++;
        }
        this.d = (int) Math.ceil(f);
        if (z4 && jv3Var != null && e69Var.K == null) {
            e69Var.K = new wd4(jv3Var);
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
        e69 e69Var = this.e;
        int i5 = e69Var.J;
        float[] fArr = e69Var.E;
        boolean z = e69Var.a;
        Paint paint = e69Var.y;
        Paint paint2 = e69Var.G;
        float[] fArr2 = e69Var.H;
        Drawable drawable = e69Var.x;
        if (i5 != i2) {
            e69Var.J = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
            paint2.setColor(i2);
            paint.setColor(yn2.o(i2, 30));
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
        path = e69Var.F;
        path.rewind();
        path2 = e69Var.F;
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF, fArr, direction);
        path3 = e69Var.F;
        canvas.drawPath(path3, paint);
        if (z && this.a != null && e69Var.K != null) {
            if (this.g == null) {
                this.g = new RectF();
            }
            int M3 = gl.M(3.333f);
            i4 = i8;
            f = f2;
            e69Var.K.c(canvas, this.g, i7 - M3, i8 - M3, i2, e69Var.e, b());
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
        path4 = e69Var.I;
        path4.rewind();
        path5 = e69Var.I;
        path5.addRoundRect(rectF, fArr2, direction);
        path6 = e69Var.I;
        canvas.drawPath(path6, paint2);
        if (!e69Var.r) {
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
