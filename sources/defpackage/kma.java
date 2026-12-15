package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class kma {
    public oj9 a;
    public ij9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public bma h;
    public float i;
    public float j;
    public jma k;
    public gma l;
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

    public final void b(Canvas canvas, hwa hwaVar, jma jmaVar) {
        Paint paint;
        Paint paint2;
        float width = (jmaVar.d / hwaVar.a) * canvas.getWidth();
        float height = (jmaVar.e / hwaVar.b) * canvas.getHeight();
        float M = bm.M(5.0f);
        boolean z = jmaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (jmaVar.d / hwaVar.a) * canvas.getWidth();
        float height2 = (jmaVar.e / hwaVar.b) * canvas.getHeight();
        float M2 = bm.M(5.0f);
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
        bma bmaVar = this.h;
        if (bmaVar != null) {
            float f = bmaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - bmaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - bmaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                bma bmaVar2 = this.h;
                fArr[0] = cos + bmaVar2.b;
                fArr[1] = ((float) ct8.d(d, fArr[1], sin)) + bmaVar2.c;
            }
        }
    }

    public final void e() {
        bma bmaVar;
        oj9 oj9Var = this.a;
        if (oj9Var != null && oj9Var.getPainting() != null && (bmaVar = this.h) != null) {
            bmaVar.f = oj9Var.getCurrentWeight();
            b68 painting = oj9Var.getPainting();
            bma bmaVar2 = this.h;
            int currentColor = oj9Var.getCurrentColor();
            if (bmaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new vc5(painting, bmaVar2, currentColor, (byte) 25));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            nj9 nj9Var = oj9Var.a;
            if (nj9Var != null) {
                nj9Var.w();
            }
            oj9Var.e.z = true;
        }
    }
}
