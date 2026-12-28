package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class a35 extends zua {
    public final wie a0;
    public final f35 b0;

    public a35(f35 f35Var, Context context, wie wieVar) {
        super(context, null);
        this.b0 = f35Var;
        this.a0 = wieVar;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void M(Drawable drawable) {
        Bitmap bitmap;
        float f;
        float f2;
        float f3;
        float f4;
        f35 f35Var = this.b0;
        u65 c = f35Var.l1.c(drawable);
        f35Var.m1.a = c;
        bha M0 = aje.M0(this.a0);
        bha bhaVar = f35Var.o1;
        bhaVar.i(1).c.a(M0.i(1).c.b);
        bhaVar.i(2).c.a(M0.i(2).c.b);
        if (c instanceof y65) {
            bitmap = ((y65) c).f;
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            bhaVar.h(null, null);
            bhaVar.f(1, null, 255);
            bhaVar.f(2, null, 255);
            return;
        }
        bhaVar.h(bitmap, ((y65) c).d);
        if (drawable instanceof v92) {
            drawable = ((v92) drawable).c(false);
        }
        boolean o = aje.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof wn7) {
            if (o) {
                f3 = 0.97f;
            } else {
                f3 = 0.92f;
            }
            nm.p2(colorMatrix, f3);
            if (o) {
                f4 = 0.12f;
            } else {
                f4 = -0.06f;
            }
            nm.h(colorMatrix, f4);
        } else {
            if (o) {
                f = 0.9f;
            } else {
                f = 0.84f;
            }
            nm.p2(colorMatrix, f);
            if (o) {
                f2 = -0.04f;
            } else {
                f2 = 0.06f;
            }
            nm.h(colorMatrix, f2);
        }
        bhaVar.f(1, colorMatrix, 255);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        nm.i(colorMatrix2, 0.26f);
        nm.p2(colorMatrix2, 0.92f);
        bhaVar.f(2, colorMatrix2, 255);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            f35 f35Var = this.b0;
            u65 u65Var = f35Var.m1.a;
            if (u65Var instanceof y65) {
                y65 y65Var = (y65) u65Var;
                int width = getWidth();
                int height = getHeight();
                y65Var.h = width;
                y65Var.n = height;
            }
            f35Var.m1.n(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.b0.x1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b0.z0();
    }
}
