package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class bwa {
    public fs9 a;
    public zr9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public sva h;
    public float i;
    public float j;
    public awa k;
    public xva l;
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

    public final void b(Canvas canvas, c6b c6bVar, awa awaVar) {
        Paint paint;
        Paint paint2;
        float width = (awaVar.d / c6bVar.a) * canvas.getWidth();
        float height = (awaVar.e / c6bVar.b) * canvas.getHeight();
        float M = cn.M(5.0f);
        boolean z = awaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (awaVar.d / c6bVar.a) * canvas.getWidth();
        float height2 = (awaVar.e / c6bVar.b) * canvas.getHeight();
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
        sva svaVar = this.h;
        if (svaVar != null) {
            float f = svaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - svaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - svaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                sva svaVar2 = this.h;
                fArr[0] = cos + svaVar2.b;
                fArr[1] = ((float) j19.d(d, fArr[1], sin)) + svaVar2.c;
            }
        }
    }

    public final void e() {
        sva svaVar;
        fs9 fs9Var = this.a;
        if (fs9Var != null && fs9Var.getPainting() != null && (svaVar = this.h) != null) {
            svaVar.f = fs9Var.getCurrentWeight();
            he8 painting = fs9Var.getPainting();
            sva svaVar2 = this.h;
            int currentColor = fs9Var.getCurrentColor();
            if (svaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new xf5(painting, svaVar2, currentColor, (byte) 24));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            es9 es9Var = fs9Var.a;
            if (es9Var != null) {
                es9Var.E();
            }
            fs9Var.e.z = true;
        }
    }
}
