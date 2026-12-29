package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class n53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final o53 d;

    public n53(o53 o53Var, Context context) {
        super(context);
        this.d = o53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        g53 g53Var = this.d.h;
        float f = g53Var.I;
        if (!z) {
            i = nm.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - g53Var.H) - nm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - nm.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float V1;
        float V12;
        boolean z;
        tv6 tv6Var;
        float f;
        float f2;
        wj8 wj8Var;
        float f3;
        float f4;
        o53 o53Var = this.d;
        g53 g53Var = o53Var.h;
        int[] iArr = o53Var.y;
        hlb hlbVar = o53Var.a;
        if (o53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (o53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (o53Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, hlbVar.getWidth(), hlbVar.getHeight());
            int[] iArr2 = o53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            nm.Z1(o53Var.s, rectF, rectF2, rectF);
            float Y1 = nm.Y1(o53Var.s, nm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = o53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = o53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (o53Var.I) {
                o53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            tv6 tv6Var2 = o53Var.b.M0;
            if (tv6Var2 != null) {
                f4 = tv6Var2.e;
                f3 = tv6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V13 = nm.V1(1.0f, (o53Var.b.getScaleX() * (wj8Var.getWidth() / f4)) / hlbVar.getWidth(), f6);
            canvas.scale(V13, V13);
            canvas.rotate(o53Var.b.getRotation() * f6);
            canvas.translate(((o53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((o53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = g53Var.I;
        if (!z2) {
            i = nm.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + nm.M(16.0f)) * f5, (((getContainerHeight() + nm.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = o53Var.b.getContentWidth();
            float contentHeight = o53Var.b.getContentHeight();
            tv6 tv6Var3 = o53Var.b.M0;
            if (tv6Var3 != null) {
                f2 = tv6Var3.e;
                f = tv6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V14 = (nm.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V15 = (nm.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V16 = nm.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V14) * V16, (-V15) * V16, V14 * V16, V15 * V16);
        }
        currentWidth = o53Var.getCurrentWidth();
        s53 s53Var = o53Var.H;
        currentHeight = o53Var.getCurrentHeight();
        int i3 = s53Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z3 = sh4.z(s53Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(s53Var.d * 1.0f, s53Var.e * 1.0f);
        float f10 = (s53Var.f / z3) * containerWidth;
        wj8 wj8Var2 = o53Var.b;
        if (wj8Var2 != null && (tv6Var = wj8Var2.M0) != null) {
            V1 = nm.V1(tv6Var.c, f10, f5);
        } else {
            V1 = nm.V1(1.0f, f10, f5);
        }
        canvas.scale(V1, V1);
        canvas.translate(s53Var.b * f8 * 1.0f, s53Var.c * f9 * 1.0f);
        float f11 = o53Var.d.f(false, i3) + o53Var.b.getOrientation() + s53Var.g;
        tv6 tv6Var4 = o53Var.b.M0;
        if (tv6Var4 == null) {
            V12 = nm.V1(0.0f, f11, o53Var.s);
        } else {
            V12 = nm.V1(tv6Var4.d + tv6Var4.k, f11, o53Var.s);
        }
        canvas.rotate(V12);
        canvas.rotate(o53Var.b.getOrientation());
        sn snVar = o53Var.c;
        if (o53Var.I) {
            tv6 tv6Var5 = o53Var.b.M0;
            if (tv6Var5 != null && tv6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            x53 x53Var = g53Var.P;
            if (x53Var != null) {
                z = x53Var.j;
            }
            z = false;
        }
        canvas.scale(nm.V1(1.0f, -1.0f, snVar.e(z)), 1.0f);
        canvas.translate((-o53Var.b.getContentWidth()) / 2.0f, (-o53Var.b.getContentHeight()) / 2.0f);
        wj8 wj8Var3 = o53Var.b;
        Paint paint2 = wj8Var3.K0;
        Bitmap bitmap = wj8Var3.F0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
