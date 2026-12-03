package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class o53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final p53 d;

    public o53(p53 p53Var, Context context) {
        super(context);
        this.d = p53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        h53 h53Var = this.d.h;
        float f = h53Var.F;
        if (!z) {
            i = ol.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - h53Var.E) - ol.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - ol.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float S1;
        float S12;
        boolean z;
        cs6 cs6Var;
        float f;
        float f2;
        ve8 ve8Var;
        float f3;
        float f4;
        p53 p53Var = this.d;
        h53 h53Var = p53Var.h;
        int[] iArr = p53Var.y;
        chb chbVar = p53Var.a;
        if (p53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (p53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (p53Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, chbVar.getWidth(), chbVar.getHeight());
            int[] iArr2 = p53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = ol.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            ol.W1(p53Var.s, rectF, rectF2, rectF);
            float V1 = ol.V1(p53Var.s, ol.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = p53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = p53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (p53Var.F) {
                p53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            cs6 cs6Var2 = p53Var.b.J0;
            if (cs6Var2 != null) {
                f4 = cs6Var2.e;
                f3 = cs6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float S13 = ol.S1(1.0f, (p53Var.b.getScaleX() * (ve8Var.getWidth() / f4)) / chbVar.getWidth(), f6);
            canvas.scale(S13, S13);
            canvas.rotate(p53Var.b.getRotation() * f6);
            canvas.translate(((p53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((p53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = h53Var.F;
        if (!z2) {
            i = ol.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + ol.M(16.0f)) * f5, (((getContainerHeight() + ol.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = p53Var.b.getContentWidth();
            float contentHeight = p53Var.b.getContentHeight();
            cs6 cs6Var3 = p53Var.b.J0;
            if (cs6Var3 != null) {
                f2 = cs6Var3.e;
                f = cs6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float S14 = (ol.S1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float S15 = (ol.S1(1.0f, f, f6) * contentHeight) / 2.0f;
            float S16 = ol.S1(1.0f, 4.0f, f5);
            canvas.clipRect((-S14) * S16, (-S15) * S16, S14 * S16, S15 * S16);
        }
        currentWidth = p53Var.getCurrentWidth();
        t53 t53Var = p53Var.E;
        currentHeight = p53Var.getCurrentHeight();
        int i3 = t53Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = ig4.A(t53Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(t53Var.d * 1.0f, t53Var.e * 1.0f);
        float f10 = (t53Var.f / A) * containerWidth;
        ve8 ve8Var2 = p53Var.b;
        if (ve8Var2 != null && (cs6Var = ve8Var2.J0) != null) {
            S1 = ol.S1(cs6Var.c, f10, f5);
        } else {
            S1 = ol.S1(1.0f, f10, f5);
        }
        canvas.scale(S1, S1);
        canvas.translate(t53Var.b * f8 * 1.0f, t53Var.c * f9 * 1.0f);
        float e = p53Var.d.e(false, i3) + p53Var.b.getOrientation() + t53Var.g;
        cs6 cs6Var4 = p53Var.b.J0;
        if (cs6Var4 == null) {
            S12 = ol.S1(0.0f, e, p53Var.s);
        } else {
            S12 = ol.S1(cs6Var4.d + cs6Var4.k, e, p53Var.s);
        }
        canvas.rotate(S12);
        canvas.rotate(p53Var.b.getOrientation());
        tm tmVar = p53Var.c;
        if (p53Var.F) {
            cs6 cs6Var5 = p53Var.b.J0;
            if (cs6Var5 != null && cs6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            y53 y53Var = h53Var.M;
            if (y53Var != null) {
                z = y53Var.j;
            }
            z = false;
        }
        canvas.scale(ol.S1(1.0f, -1.0f, tmVar.d(z)), 1.0f);
        canvas.translate((-p53Var.b.getContentWidth()) / 2.0f, (-p53Var.b.getContentHeight()) / 2.0f);
        ve8 ve8Var3 = p53Var.b;
        Paint paint2 = ve8Var3.H0;
        Bitmap bitmap = ve8Var3.C0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
