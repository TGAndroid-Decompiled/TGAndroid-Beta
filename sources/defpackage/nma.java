package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class nma {
    public rj9 a;
    public lj9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public ema h;
    public float i;
    public float j;
    public mma k;
    public jma l;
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

    public final void b(Canvas canvas, kwa kwaVar, mma mmaVar) {
        Paint paint;
        Paint paint2;
        float width = (mmaVar.d / kwaVar.a) * canvas.getWidth();
        float height = (mmaVar.e / kwaVar.b) * canvas.getHeight();
        float M = bm.M(5.0f);
        boolean z = mmaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (mmaVar.d / kwaVar.a) * canvas.getWidth();
        float height2 = (mmaVar.e / kwaVar.b) * canvas.getHeight();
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
        ema emaVar = this.h;
        if (emaVar != null) {
            float f = emaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - emaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - emaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                ema emaVar2 = this.h;
                fArr[0] = cos + emaVar2.b;
                fArr[1] = ((float) ft8.d(d, fArr[1], sin)) + emaVar2.c;
            }
        }
    }

    public final void e() {
        ema emaVar;
        rj9 rj9Var = this.a;
        if (rj9Var != null && rj9Var.getPainting() != null && (emaVar = this.h) != null) {
            emaVar.f = rj9Var.getCurrentWeight();
            e68 painting = rj9Var.getPainting();
            ema emaVar2 = this.h;
            int currentColor = rj9Var.getCurrentColor();
            if (emaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new yc5(painting, emaVar2, currentColor, (byte) 25));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            qj9 qj9Var = rj9Var.a;
            if (qj9Var != null) {
                qj9Var.w();
            }
            rj9Var.e.z = true;
        }
    }
}
