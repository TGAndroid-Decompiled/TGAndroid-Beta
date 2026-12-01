package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class aia {
    public jf9 a;
    public df9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public rha h;
    public float i;
    public float j;
    public zha k;
    public wha l;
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

    public final void b(Canvas canvas, qra qraVar, zha zhaVar) {
        Paint paint;
        Paint paint2;
        float width = (zhaVar.d / qraVar.a) * canvas.getWidth();
        float height = (zhaVar.e / qraVar.b) * canvas.getHeight();
        float M = gl.M(5.0f);
        boolean z = zhaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (zhaVar.d / qraVar.a) * canvas.getWidth();
        float height2 = (zhaVar.e / qraVar.b) * canvas.getHeight();
        float M2 = gl.M(5.0f);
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
        rha rhaVar = this.h;
        if (rhaVar != null) {
            float f = rhaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - rhaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - rhaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                rha rhaVar2 = this.h;
                fArr[0] = cos + rhaVar2.b;
                fArr[1] = ((float) zo8.d(d, fArr[1], sin)) + rhaVar2.c;
            }
        }
    }

    public final void e() {
        rha rhaVar;
        jf9 jf9Var = this.a;
        if (jf9Var != null && jf9Var.getPainting() != null && (rhaVar = this.h) != null) {
            rhaVar.f = jf9Var.getCurrentWeight();
            w18 painting = jf9Var.getPainting();
            rha rhaVar2 = this.h;
            int currentColor = jf9Var.getCurrentColor();
            if (rhaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new j95(painting, rhaVar2, currentColor, (byte) 22));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            if9 if9Var = jf9Var.a;
            if (if9Var != null) {
                if9Var.n();
            }
            jf9Var.e.z = true;
        }
    }
}
