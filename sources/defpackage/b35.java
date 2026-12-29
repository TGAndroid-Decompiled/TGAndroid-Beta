package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class b35 extends uwa {
    public final ule a0;
    public final g35 b0;

    public b35(g35 g35Var, Context context, ule uleVar) {
        super(context, null);
        this.b0 = g35Var;
        this.a0 = uleVar;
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
        g35 g35Var = this.b0;
        v65 c = g35Var.l1.c(drawable);
        g35Var.m1.a = c;
        via M0 = yle.M0(this.a0);
        via viaVar = g35Var.o1;
        viaVar.i(1).c.a(M0.i(1).c.b);
        viaVar.i(2).c.a(M0.i(2).c.b);
        if (c instanceof z65) {
            bitmap = ((z65) c).f;
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            viaVar.h(null, null);
            viaVar.f(1, null, 255);
            viaVar.f(2, null, 255);
            return;
        }
        viaVar.h(bitmap, ((z65) c).d);
        if (drawable instanceof w92) {
            drawable = ((w92) drawable).c(false);
        }
        boolean o = yle.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof bp7) {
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
        viaVar.f(1, colorMatrix, 255);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        nm.i(colorMatrix2, 0.26f);
        nm.p2(colorMatrix2, 0.92f);
        viaVar.f(2, colorMatrix2, 255);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            g35 g35Var = this.b0;
            v65 v65Var = g35Var.m1.a;
            if (v65Var instanceof z65) {
                z65 z65Var = (z65) v65Var;
                int width = getWidth();
                int height = getHeight();
                z65Var.h = width;
                z65Var.n = height;
            }
            g35Var.m1.n(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
