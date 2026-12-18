package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class lua {
    public nq9 a;
    public hq9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public cua h;
    public float i;
    public float j;
    public kua k;
    public hua l;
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

    public final void b(Canvas canvas, g4b g4bVar, kua kuaVar) {
        Paint paint;
        Paint paint2;
        float width = (kuaVar.d / g4bVar.a) * canvas.getWidth();
        float height = (kuaVar.e / g4bVar.b) * canvas.getHeight();
        float M = cm.M(5.0f);
        boolean z = kuaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (kuaVar.d / g4bVar.a) * canvas.getWidth();
        float height2 = (kuaVar.e / g4bVar.b) * canvas.getHeight();
        float M2 = cm.M(5.0f);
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
        cua cuaVar = this.h;
        if (cuaVar != null) {
            float f = cuaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - cuaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - cuaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                cua cuaVar2 = this.h;
                fArr[0] = cos + cuaVar2.b;
                fArr[1] = ((float) wz8.d(d, fArr[1], sin)) + cuaVar2.c;
            }
        }
    }

    public final void e() {
        cua cuaVar;
        nq9 nq9Var = this.a;
        if (nq9Var != null && nq9Var.getPainting() != null && (cuaVar = this.h) != null) {
            cuaVar.f = nq9Var.getCurrentWeight();
            sc8 painting = nq9Var.getPainting();
            cua cuaVar2 = this.h;
            int currentColor = nq9Var.getCurrentColor();
            if (cuaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new rh5(painting, cuaVar2, currentColor, (byte) 25));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            mq9 mq9Var = nq9Var.a;
            if (mq9Var != null) {
                mq9Var.G();
            }
            nq9Var.e.z = true;
        }
    }
}
