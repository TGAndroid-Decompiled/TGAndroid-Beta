package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class b75 extends b6b {
    public final krd a0;
    public final g75 b0;

    public b75(g75 g75Var, Context context, krd krdVar) {
        super(context, null);
        this.b0 = g75Var;
        this.a0 = krdVar;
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
        g75 g75Var = this.b0;
        wa5 c = g75Var.l1.c(drawable);
        g75Var.m1.a = c;
        era M0 = ord.M0(this.a0);
        era eraVar = g75Var.o1;
        eraVar.i(1).c.a(M0.i(1).c.b);
        eraVar.i(2).c.a(M0.i(2).c.b);
        if (c instanceof ab5) {
            bitmap = ((ab5) c).f;
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            eraVar.h(null, null);
            eraVar.f(1, null, 255);
            eraVar.f(2, null, 255);
            return;
        }
        eraVar.h(bitmap, ((ab5) c).d);
        if (drawable instanceof xb2) {
            drawable = ((xb2) drawable).c(false);
        }
        boolean o = ord.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof zu7) {
            if (o) {
                f3 = 0.97f;
            } else {
                f3 = 0.92f;
            }
            an.p2(colorMatrix, f3);
            if (o) {
                f4 = 0.12f;
            } else {
                f4 = -0.06f;
            }
            an.h(colorMatrix, f4);
        } else {
            if (o) {
                f = 0.9f;
            } else {
                f = 0.84f;
            }
            an.p2(colorMatrix, f);
            if (o) {
                f2 = -0.04f;
            } else {
                f2 = 0.06f;
            }
            an.h(colorMatrix, f2);
        }
        eraVar.f(1, colorMatrix, 255);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        an.i(colorMatrix2, 0.26f);
        an.p2(colorMatrix2, 0.92f);
        eraVar.f(2, colorMatrix2, 255);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            g75 g75Var = this.b0;
            wa5 wa5Var = g75Var.m1.a;
            if (wa5Var instanceof ab5) {
                ab5 ab5Var = (ab5) wa5Var;
                int width = getWidth();
                int height = getHeight();
                ab5Var.h = width;
                ab5Var.n = height;
            }
            g75Var.m1.h(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
