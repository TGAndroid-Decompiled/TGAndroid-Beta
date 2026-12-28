package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class m53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final n53 d;

    public m53(n53 n53Var, Context context) {
        super(context);
        this.d = n53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        f53 f53Var = this.d.h;
        float f = f53Var.I;
        if (!z) {
            i = nm.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - f53Var.H) - nm.M(32.0f);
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
        nu6 nu6Var;
        float f;
        float f2;
        ei8 ei8Var;
        float f3;
        float f4;
        n53 n53Var = this.d;
        f53 f53Var = n53Var.h;
        int[] iArr = n53Var.y;
        mjb mjbVar = n53Var.a;
        if (n53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (n53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (n53Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, mjbVar.getWidth(), mjbVar.getHeight());
            int[] iArr2 = n53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            nm.Z1(n53Var.s, rectF, rectF2, rectF);
            float Y1 = nm.Y1(n53Var.s, nm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = n53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = n53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (n53Var.I) {
                n53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            nu6 nu6Var2 = n53Var.b.M0;
            if (nu6Var2 != null) {
                f4 = nu6Var2.e;
                f3 = nu6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V13 = nm.V1(1.0f, (n53Var.b.getScaleX() * (ei8Var.getWidth() / f4)) / mjbVar.getWidth(), f6);
            canvas.scale(V13, V13);
            canvas.rotate(n53Var.b.getRotation() * f6);
            canvas.translate(((n53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((n53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = f53Var.I;
        if (!z2) {
            i = nm.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + nm.M(16.0f)) * f5, (((getContainerHeight() + nm.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = n53Var.b.getContentWidth();
            float contentHeight = n53Var.b.getContentHeight();
            nu6 nu6Var3 = n53Var.b.M0;
            if (nu6Var3 != null) {
                f2 = nu6Var3.e;
                f = nu6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V14 = (nm.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V15 = (nm.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V16 = nm.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V14) * V16, (-V15) * V16, V14 * V16, V15 * V16);
        }
        currentWidth = n53Var.getCurrentWidth();
        r53 r53Var = n53Var.H;
        currentHeight = n53Var.getCurrentHeight();
        int i3 = r53Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z3 = rh4.z(r53Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(r53Var.d * 1.0f, r53Var.e * 1.0f);
        float f10 = (r53Var.f / z3) * containerWidth;
        ei8 ei8Var2 = n53Var.b;
        if (ei8Var2 != null && (nu6Var = ei8Var2.M0) != null) {
            V1 = nm.V1(nu6Var.c, f10, f5);
        } else {
            V1 = nm.V1(1.0f, f10, f5);
        }
        canvas.scale(V1, V1);
        canvas.translate(r53Var.b * f8 * 1.0f, r53Var.c * f9 * 1.0f);
        float f11 = n53Var.d.f(false, i3) + n53Var.b.getOrientation() + r53Var.g;
        nu6 nu6Var4 = n53Var.b.M0;
        if (nu6Var4 == null) {
            V12 = nm.V1(0.0f, f11, n53Var.s);
        } else {
            V12 = nm.V1(nu6Var4.d + nu6Var4.k, f11, n53Var.s);
        }
        canvas.rotate(V12);
        canvas.rotate(n53Var.b.getOrientation());
        sn snVar = n53Var.c;
        if (n53Var.I) {
            nu6 nu6Var5 = n53Var.b.M0;
            if (nu6Var5 != null && nu6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            w53 w53Var = f53Var.P;
            if (w53Var != null) {
                z = w53Var.j;
            }
            z = false;
        }
        canvas.scale(nm.V1(1.0f, -1.0f, snVar.e(z)), 1.0f);
        canvas.translate((-n53Var.b.getContentWidth()) / 2.0f, (-n53Var.b.getContentHeight()) / 2.0f);
        ei8 ei8Var3 = n53Var.b;
        Paint paint2 = ei8Var3.K0;
        Bitmap bitmap = ei8Var3.F0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
