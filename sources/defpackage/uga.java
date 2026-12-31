package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class uga {
    public cf9 a;
    public we9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public kga h;
    public float i;
    public float j;
    public tga k;
    public qga l;
    public ArrayList m;
    public ArrayList n;
    public Matrix o;
    public float[] p;

    public static float a(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float max = Math.max(Math.min((((f2 - f4) * f8) + ((f - f3) * f7)) / ((f8 * f8) + (f7 * f7)), 1.0f), 0.0f);
        float f9 = ((f7 * max) + f3) - f;
        float f10 = ((max * f8) + f4) - f2;
        return (float) Math.sqrt((f10 * f10) + (f9 * f9));
    }

    public final void b(Canvas canvas, xpa xpaVar, tga tgaVar) {
        Paint paint;
        Paint paint2;
        float width = (tgaVar.d / xpaVar.a) * canvas.getWidth();
        float height = (tgaVar.e / xpaVar.b) * canvas.getHeight();
        float M = pm.M(5.0f);
        boolean z = tgaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (tgaVar.d / xpaVar.a) * canvas.getWidth();
        float height2 = (tgaVar.e / xpaVar.b) * canvas.getHeight();
        float M2 = pm.M(5.0f);
        if (z) {
            paint2 = this.e;
        } else {
            paint2 = this.g;
        }
        canvas.drawCircle(width2, height2, M2, paint2);
    }

    public final void c(float f, float f2, boolean z) {
        float[] fArr = this.p;
        fArr[0] = f;
        fArr[1] = f2;
        d(z);
    }

    public final void d(boolean z) {
        int i;
        float[] fArr = this.p;
        kga kgaVar = this.h;
        if (kgaVar != null) {
            float f = kgaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - kgaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - kgaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                kga kgaVar2 = this.h;
                fArr[0] = cos + kgaVar2.b;
                fArr[1] = ((float) qp8.d(d, fArr[1], sin)) + kgaVar2.c;
            }
        }
    }

    public final void e() {
        kga kgaVar;
        cf9 cf9Var = this.a;
        if (cf9Var != null && cf9Var.getPainting() != null && (kgaVar = this.h) != null) {
            kgaVar.f = cf9Var.getCurrentWeight();
            q38 painting = cf9Var.getPainting();
            kga kgaVar2 = this.h;
            int currentColor = cf9Var.getCurrentColor();
            if (kgaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new t85(painting, kgaVar2, currentColor, (byte) 24));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            bf9 bf9Var = cf9Var.a;
            if (bf9Var != null) {
                bf9Var.L();
            }
            cf9Var.e.z = true;
        }
    }
}
