package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class f63 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final g63 d;

    public f63(g63 g63Var, Context context) {
        super(context);
        this.d = g63Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        y53 y53Var = this.d.h;
        float f = y53Var.F;
        if (!z) {
            i = bm.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - y53Var.E) - bm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - bm.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float V1;
        float V12;
        boolean z;
        ov6 ov6Var;
        float f;
        float f2;
        dk8 dk8Var;
        float f3;
        float f4;
        g63 g63Var = this.d;
        y53 y53Var = g63Var.h;
        int[] iArr = g63Var.y;
        nnb nnbVar = g63Var.a;
        if (g63Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (g63Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (g63Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, nnbVar.getWidth(), nnbVar.getHeight());
            int[] iArr2 = g63Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            bm.Z1(g63Var.s, rectF, rectF2, rectF);
            float Y1 = bm.Y1(g63Var.s, bm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = g63Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = g63Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (g63Var.F) {
                g63Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            ov6 ov6Var2 = g63Var.b.J0;
            if (ov6Var2 != null) {
                f4 = ov6Var2.e;
                f3 = ov6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V13 = bm.V1(1.0f, (g63Var.b.getScaleX() * (dk8Var.getWidth() / f4)) / nnbVar.getWidth(), f6);
            canvas.scale(V13, V13);
            canvas.rotate(g63Var.b.getRotation() * f6);
            canvas.translate(((g63Var.b.getContentWidth() * f4) / 2.0f) * f6, ((g63Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = y53Var.F;
        if (!z2) {
            i = bm.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + bm.M(16.0f)) * f5, (((getContainerHeight() + bm.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = g63Var.b.getContentWidth();
            float contentHeight = g63Var.b.getContentHeight();
            ov6 ov6Var3 = g63Var.b.J0;
            if (ov6Var3 != null) {
                f2 = ov6Var3.e;
                f = ov6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V14 = (bm.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V15 = (bm.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V16 = bm.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V14) * V16, (-V15) * V16, V14 * V16, V15 * V16);
        }
        currentWidth = g63Var.getCurrentWidth();
        k63 k63Var = g63Var.E;
        currentHeight = g63Var.getCurrentHeight();
        int i3 = k63Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z3 = ho4.z(k63Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(k63Var.d * 1.0f, k63Var.e * 1.0f);
        float f10 = (k63Var.f / z3) * containerWidth;
        dk8 dk8Var2 = g63Var.b;
        if (dk8Var2 != null && (ov6Var = dk8Var2.J0) != null) {
            V1 = bm.V1(ov6Var.c, f10, f5);
        } else {
            V1 = bm.V1(1.0f, f10, f5);
        }
        canvas.scale(V1, V1);
        canvas.translate(k63Var.b * f8 * 1.0f, k63Var.c * f9 * 1.0f);
        float f11 = g63Var.d.f(false, i3) + g63Var.b.getOrientation() + k63Var.g;
        ov6 ov6Var4 = g63Var.b.J0;
        if (ov6Var4 == null) {
            V12 = bm.V1(0.0f, f11, g63Var.s);
        } else {
            V12 = bm.V1(ov6Var4.d + ov6Var4.k, f11, g63Var.s);
        }
        canvas.rotate(V12);
        canvas.rotate(g63Var.b.getOrientation());
        gn gnVar = g63Var.c;
        if (g63Var.F) {
            ov6 ov6Var5 = g63Var.b.J0;
            if (ov6Var5 != null && ov6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            p63 p63Var = y53Var.M;
            if (p63Var != null) {
                z = p63Var.j;
            }
            z = false;
        }
        canvas.scale(bm.V1(1.0f, -1.0f, gnVar.e(z)), 1.0f);
        canvas.translate((-g63Var.b.getContentWidth()) / 2.0f, (-g63Var.b.getContentHeight()) / 2.0f);
        dk8 dk8Var3 = g63Var.b;
        Paint paint2 = dk8Var3.H0;
        Bitmap bitmap = dk8Var3.C0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
