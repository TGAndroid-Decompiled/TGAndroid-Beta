package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class p83 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final q83 d;

    public p83(q83 q83Var, Context context) {
        super(context);
        this.d = q83Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        i83 i83Var = this.d.h;
        float f = i83Var.I;
        if (!z) {
            i = cn.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - i83Var.H) - cn.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - cn.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float V1;
        float V12;
        boolean z;
        d17 d17Var;
        float f;
        float f2;
        sp8 sp8Var;
        float f3;
        float f4;
        q83 q83Var = this.d;
        i83 i83Var = q83Var.h;
        int[] iArr = q83Var.y;
        jub jubVar = q83Var.a;
        if (q83Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (q83Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (q83Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, jubVar.getWidth(), jubVar.getHeight());
            int[] iArr2 = q83Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            cn.Z1(q83Var.s, rectF, rectF2, rectF);
            float Y1 = cn.Y1(q83Var.s, cn.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = q83Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = q83Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (q83Var.I) {
                q83Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            d17 d17Var2 = q83Var.b.M0;
            if (d17Var2 != null) {
                f4 = d17Var2.e;
                f3 = d17Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V13 = cn.V1(1.0f, (q83Var.b.getScaleX() * (sp8Var.getWidth() / f4)) / jubVar.getWidth(), f6);
            canvas.scale(V13, V13);
            canvas.rotate(q83Var.b.getRotation() * f6);
            canvas.translate(((q83Var.b.getContentWidth() * f4) / 2.0f) * f6, ((q83Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = i83Var.I;
        if (!z2) {
            i = cn.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + cn.M(16.0f)) * f5, (((getContainerHeight() + cn.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = q83Var.b.getContentWidth();
            float contentHeight = q83Var.b.getContentHeight();
            d17 d17Var3 = q83Var.b.M0;
            if (d17Var3 != null) {
                f2 = d17Var3.e;
                f = d17Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V14 = (cn.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V15 = (cn.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V16 = cn.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V14) * V16, (-V15) * V16, V14 * V16, V15 * V16);
        }
        currentWidth = q83Var.getCurrentWidth();
        u83 u83Var = q83Var.H;
        currentHeight = q83Var.getCurrentHeight();
        int i3 = u83Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z3 = pl4.z(u83Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(u83Var.d * 1.0f, u83Var.e * 1.0f);
        float f10 = (u83Var.f / z3) * containerWidth;
        sp8 sp8Var2 = q83Var.b;
        if (sp8Var2 != null && (d17Var = sp8Var2.M0) != null) {
            V1 = cn.V1(d17Var.c, f10, f5);
        } else {
            V1 = cn.V1(1.0f, f10, f5);
        }
        canvas.scale(V1, V1);
        canvas.translate(u83Var.b * f8 * 1.0f, u83Var.c * f9 * 1.0f);
        float f11 = q83Var.d.f(false, i3) + q83Var.b.getOrientation() + u83Var.g;
        d17 d17Var4 = q83Var.b.M0;
        if (d17Var4 == null) {
            V12 = cn.V1(0.0f, f11, q83Var.s);
        } else {
            V12 = cn.V1(d17Var4.d + d17Var4.k, f11, q83Var.s);
        }
        canvas.rotate(V12);
        canvas.rotate(q83Var.b.getOrientation());
        io ioVar = q83Var.c;
        if (q83Var.I) {
            d17 d17Var5 = q83Var.b.M0;
            if (d17Var5 != null && d17Var5.l) {
                z = true;
            }
            z = false;
        } else {
            z83 z83Var = i83Var.P;
            if (z83Var != null) {
                z = z83Var.j;
            }
            z = false;
        }
        canvas.scale(cn.V1(1.0f, -1.0f, ioVar.e(z)), 1.0f);
        canvas.translate((-q83Var.b.getContentWidth()) / 2.0f, (-q83Var.b.getContentHeight()) / 2.0f);
        sp8 sp8Var3 = q83Var.b;
        Paint paint2 = sp8Var3.K0;
        Bitmap bitmap = sp8Var3.F0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
