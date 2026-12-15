package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;
public final class k63 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final l63 d;

    public k63(l63 l63Var, Context context) {
        super(context);
        this.d = l63Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        int i;
        boolean z = getContext() instanceof BubbleActivity;
        d63 d63Var = this.d.h;
        float f = d63Var.F;
        if (!z) {
            i = bm.m;
        } else {
            i = 0;
        }
        float f2 = f + i;
        return ((getHeight() - f2) - d63Var.E) - bm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - bm.M(32.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int currentWidth;
        int currentHeight;
        float U1;
        float U12;
        boolean z;
        lu6 lu6Var;
        float f;
        float f2;
        mi8 mi8Var;
        float f3;
        float f4;
        l63 l63Var = this.d;
        d63 d63Var = l63Var.h;
        int[] iArr = l63Var.y;
        mlb mlbVar = l63Var.a;
        if (l63Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (l63Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (l63Var.s < 1.0f) {
            this.b.rewind();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, mlbVar.getWidth(), mlbVar.getHeight());
            int[] iArr2 = l63Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            bm.Y1(l63Var.s, rectF, rectF2, rectF);
            float X1 = bm.X1(l63Var.s, bm.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = l63Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = l63Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        int i2 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            if (l63Var.F) {
                l63Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            lu6 lu6Var2 = l63Var.b.J0;
            if (lu6Var2 != null) {
                f4 = lu6Var2.e;
                f3 = lu6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float U13 = bm.U1(1.0f, (l63Var.b.getScaleX() * (mi8Var.getWidth() / f4)) / mlbVar.getWidth(), f6);
            canvas.scale(U13, U13);
            canvas.rotate(l63Var.b.getRotation() * f6);
            canvas.translate(((l63Var.b.getContentWidth() * f4) / 2.0f) * f6, ((l63Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        boolean z2 = getContext() instanceof BubbleActivity;
        float f7 = d63Var.F;
        if (!z2) {
            i = bm.m;
        } else {
            i = 0;
        }
        canvas.translate(((getContainerWidth() / 2.0f) + bm.M(16.0f)) * f5, (((getContainerHeight() + bm.M(32.0f)) / 2.0f) + f7 + i) * f5);
        if (i2 > 0) {
            float contentWidth = l63Var.b.getContentWidth();
            float contentHeight = l63Var.b.getContentHeight();
            lu6 lu6Var3 = l63Var.b.J0;
            if (lu6Var3 != null) {
                f2 = lu6Var3.e;
                f = lu6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float U14 = (bm.U1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float U15 = (bm.U1(1.0f, f, f6) * contentHeight) / 2.0f;
            float U16 = bm.U1(1.0f, 4.0f, f5);
            canvas.clipRect((-U14) * U16, (-U15) * U16, U14 * U16, U15 * U16);
        }
        currentWidth = l63Var.getCurrentWidth();
        p63 p63Var = l63Var.E;
        currentHeight = l63Var.getCurrentHeight();
        int i3 = p63Var.i;
        if (i3 == 90 || i3 == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z3 = jo4.z(p63Var.l, 1.0f, f6, 1.0f);
        float f8 = currentWidth;
        float containerWidth = getContainerWidth() / f8;
        float f9 = currentHeight;
        if (containerWidth * f9 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f9;
        }
        canvas.translate(p63Var.d * 1.0f, p63Var.e * 1.0f);
        float f10 = (p63Var.f / z3) * containerWidth;
        mi8 mi8Var2 = l63Var.b;
        if (mi8Var2 != null && (lu6Var = mi8Var2.J0) != null) {
            U1 = bm.U1(lu6Var.c, f10, f5);
        } else {
            U1 = bm.U1(1.0f, f10, f5);
        }
        canvas.scale(U1, U1);
        canvas.translate(p63Var.b * f8 * 1.0f, p63Var.c * f9 * 1.0f);
        float e = l63Var.d.e(false, i3) + l63Var.b.getOrientation() + p63Var.g;
        lu6 lu6Var4 = l63Var.b.J0;
        if (lu6Var4 == null) {
            U12 = bm.U1(0.0f, e, l63Var.s);
        } else {
            U12 = bm.U1(lu6Var4.d + lu6Var4.k, e, l63Var.s);
        }
        canvas.rotate(U12);
        canvas.rotate(l63Var.b.getOrientation());
        gn gnVar = l63Var.c;
        if (l63Var.F) {
            lu6 lu6Var5 = l63Var.b.J0;
            if (lu6Var5 != null && lu6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            u63 u63Var = d63Var.M;
            if (u63Var != null) {
                z = u63Var.j;
            }
            z = false;
        }
        canvas.scale(bm.U1(1.0f, -1.0f, gnVar.d(z)), 1.0f);
        canvas.translate((-l63Var.b.getContentWidth()) / 2.0f, (-l63Var.b.getContentHeight()) / 2.0f);
        mi8 mi8Var3 = l63Var.b;
        Paint paint2 = mi8Var3.H0;
        Bitmap bitmap = mi8Var3.C0;
        if (bitmap != null) {
            paint2.setAlpha(255);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
