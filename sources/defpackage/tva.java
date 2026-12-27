package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class tva {
    public zr9 a;
    public tr9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public kva h;
    public float i;
    public float j;
    public sva k;
    public pva l;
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

    public final void b(Canvas canvas, v5b v5bVar, sva svaVar) {
        Paint paint;
        Paint paint2;
        float width = (svaVar.d / v5bVar.a) * canvas.getWidth();
        float height = (svaVar.e / v5bVar.b) * canvas.getHeight();
        float M = an.M(5.0f);
        boolean z = svaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (svaVar.d / v5bVar.a) * canvas.getWidth();
        float height2 = (svaVar.e / v5bVar.b) * canvas.getHeight();
        float M2 = an.M(5.0f);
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
        kva kvaVar = this.h;
        if (kvaVar != null) {
            float f = kvaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - kvaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - kvaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                kva kvaVar2 = this.h;
                fArr[0] = cos + kvaVar2.b;
                fArr[1] = ((float) g19.d(d, fArr[1], sin)) + kvaVar2.c;
            }
        }
    }

    public final void e() {
        kva kvaVar;
        zr9 zr9Var = this.a;
        if (zr9Var != null && zr9Var.getPainting() != null && (kvaVar = this.h) != null) {
            kvaVar.f = zr9Var.getCurrentWeight();
            ce8 painting = zr9Var.getPainting();
            kva kvaVar2 = this.h;
            int currentColor = zr9Var.getCurrentColor();
            if (kvaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new pf5(painting, kvaVar2, currentColor, (byte) 24));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            yr9 yr9Var = zr9Var.a;
            if (yr9Var != null) {
                yr9Var.J();
            }
            zr9Var.e.z = true;
        }
    }
}
