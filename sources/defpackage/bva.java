package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class bva {
    public fr9 a;
    public zq9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public sua h;
    public float i;
    public float j;
    public ava k;
    public xua l;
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

    public final void b(Canvas canvas, d5b d5bVar, ava avaVar) {
        Paint paint;
        Paint paint2;
        float width = (avaVar.d / d5bVar.a) * canvas.getWidth();
        float height = (avaVar.e / d5bVar.b) * canvas.getHeight();
        float M = cn.M(5.0f);
        boolean z = avaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (avaVar.d / d5bVar.a) * canvas.getWidth();
        float height2 = (avaVar.e / d5bVar.b) * canvas.getHeight();
        float M2 = cn.M(5.0f);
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
        sua suaVar = this.h;
        if (suaVar != null) {
            float f = suaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - suaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - suaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                sua suaVar2 = this.h;
                fArr[0] = cos + suaVar2.b;
                fArr[1] = ((float) k09.d(d, fArr[1], sin)) + suaVar2.c;
            }
        }
    }

    public final void e() {
        sua suaVar;
        fr9 fr9Var = this.a;
        if (fr9Var != null && fr9Var.getPainting() != null && (suaVar = this.h) != null) {
            suaVar.f = fr9Var.getCurrentWeight();
            hd8 painting = fr9Var.getPainting();
            sua suaVar2 = this.h;
            int currentColor = fr9Var.getCurrentColor();
            if (suaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new tf5(painting, suaVar2, currentColor, (byte) 24));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            er9 er9Var = fr9Var.a;
            if (er9Var != null) {
                er9Var.E();
            }
            fr9Var.e.z = true;
        }
    }
}
