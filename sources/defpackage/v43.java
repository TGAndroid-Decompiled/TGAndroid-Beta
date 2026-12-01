package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class v43 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final w43 d;

    public v43(w43 w43Var, Context context) {
        super(context);
        this.d = w43Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        o43 o43Var = this.d.h;
        float f = o43Var.F;
        if (!z) {
            i = gl.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - o43Var.E) - gl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - gl.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float S1;
        float S12;
        boolean z;
        kr6 kr6Var;
        float f;
        float f2;
        fe8 fe8Var;
        float f3;
        float f4;
        w43 w43Var = this.d;
        o43 o43Var = w43Var.h;
        int[] iArr = w43Var.y;
        jgb jgbVar = w43Var.a;
        if (w43Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (w43Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (w43Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, jgbVar.getWidth(), jgbVar.getHeight());
            int[] iArr2 = w43Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            gl.W1(w43Var.s, rectF, rectF2, rectF);
            float V1 = gl.V1(w43Var.s, gl.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = w43Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = w43Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (w43Var.F) {
                w43Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            kr6 kr6Var2 = w43Var.b.J0;
            if (kr6Var2 != null) {
                f4 = kr6Var2.e;
                f3 = kr6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float S13 = gl.S1(1.0f, (w43Var.b.getScaleX() * (fe8Var.getWidth() / f4)) / jgbVar.getWidth(), f6);
            canvas.scale(S13, S13);
            canvas.rotate(w43Var.b.getRotation() * f6);
            canvas.translate(((w43Var.b.getContentWidth() * f4) / 2.0f) * f6, ((w43Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = o43Var.F;
        if (!z2) {
            i = gl.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + gl.M(16.0f)) * f5, (((getContainerHeight() + gl.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = w43Var.b.getContentWidth();
            float contentHeight = w43Var.b.getContentHeight();
            kr6 kr6Var3 = w43Var.b.J0;
            if (kr6Var3 != null) {
                f2 = kr6Var3.e;
                f = kr6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float S14 = (gl.S1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float S15 = (gl.S1(1.0f, f, f6) * contentHeight) / 2.0f;
            float S16 = gl.S1(1.0f, 4.0f, f5);
            canvas.clipRect((-S14) * S16, (-S15) * S16, S14 * S16, S15 * S16);
        }
        currentWidth = w43Var.getCurrentWidth();
        a53 a53Var = w43Var.E;
        currentHeight = w43Var.getCurrentHeight();
        int i3 = a53Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = of4.A(a53Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(a53Var.d * 1.0f, a53Var.e * 1.0f);
        float f10 = (a53Var.f / A) * containerWidth;
        fe8 fe8Var2 = w43Var.b;
        if (fe8Var2 != null && (kr6Var = fe8Var2.J0) != null) {
            S1 = gl.S1(kr6Var.c, f10, f5);
        } else {
            S1 = gl.S1(1.0f, f10, f5);
        }
        canvas.scale(S1, S1);
        canvas.translate(a53Var.b * f8 * 1.0f, a53Var.c * f9 * 1.0f);
        float e = w43Var.d.e(false, i3) + w43Var.b.getOrientation() + a53Var.g;
        kr6 kr6Var4 = w43Var.b.J0;
        if (kr6Var4 == null) {
            S12 = gl.S1(0.0f, e, w43Var.s);
        } else {
            S12 = gl.S1(kr6Var4.d + kr6Var4.k, e, w43Var.s);
        }
        canvas.rotate(S12);
        canvas.rotate(w43Var.b.getOrientation());
        lm lmVar = w43Var.c;
        if (w43Var.F) {
            kr6 kr6Var5 = w43Var.b.J0;
            if (kr6Var5 != null && kr6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            f53 f53Var = o43Var.M;
            if (f53Var != null) {
                z = f53Var.j;
            }
            z = false;
        }
        canvas.scale(gl.S1(1.0f, -1.0f, lmVar.d(z)), 1.0f);
        canvas.translate((-w43Var.b.getContentWidth()) / 2.0f, (-w43Var.b.getContentHeight()) / 2.0f);
        fe8 fe8Var3 = w43Var.b;
        Paint paint2 = fe8Var3.H0;
        Bitmap bitmap = fe8Var3.C0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
