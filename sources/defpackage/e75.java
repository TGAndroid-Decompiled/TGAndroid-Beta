package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class e75 extends j5b {
    public final z6c a0;
    public final j75 b0;

    public e75(j75 j75Var, Context context, z6c z6cVar) {
        super(context, null);
        this.b0 = j75Var;
        this.a0 = z6cVar;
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
        j75 j75Var = this.b0;
        ab5 c = j75Var.l1.c(drawable);
        j75Var.m1.a = c;
        mqa M0 = d7c.M0(this.a0);
        mqa mqaVar = j75Var.o1;
        mqaVar.i(1).c.a(M0.i(1).c.b);
        mqaVar.i(2).c.a(M0.i(2).c.b);
        if (c instanceof eb5) {
            bitmap = ((eb5) c).f;
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            mqaVar.h(null, null);
            mqaVar.f(1, null, 255);
            mqaVar.f(2, null, 255);
            return;
        }
        mqaVar.h(bitmap, ((eb5) c).d);
        if (drawable instanceof dc2) {
            drawable = ((dc2) drawable).c(false);
        }
        boolean o = d7c.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof pu7) {
            if (o) {
                f3 = 0.97f;
            } else {
                f3 = 0.92f;
            }
            cn.p2(colorMatrix, f3);
            if (o) {
                f4 = 0.12f;
            } else {
                f4 = -0.06f;
            }
            cn.h(colorMatrix, f4);
        } else {
            if (o) {
                f = 0.9f;
            } else {
                f = 0.84f;
            }
            cn.p2(colorMatrix, f);
            if (o) {
                f2 = -0.04f;
            } else {
                f2 = 0.06f;
            }
            cn.h(colorMatrix, f2);
        }
        mqaVar.f(1, colorMatrix, 255);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        cn.i(colorMatrix2, 0.26f);
        cn.p2(colorMatrix2, 0.92f);
        mqaVar.f(2, colorMatrix2, 255);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            j75 j75Var = this.b0;
            ab5 ab5Var = j75Var.m1.a;
            if (ab5Var instanceof eb5) {
                eb5 eb5Var = (eb5) ab5Var;
                int width = getWidth();
                int height = getHeight();
                eb5Var.h = width;
                eb5Var.n = height;
            }
            j75Var.m1.h(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
