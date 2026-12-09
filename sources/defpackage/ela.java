package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class ela {
    public si9 a;
    public mi9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public uka h;
    public float i;
    public float j;
    public dla k;
    public ala l;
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

    public final void b(Canvas canvas, cva cvaVar, dla dlaVar) {
        Paint paint;
        Paint paint2;
        float width = (dlaVar.d / cvaVar.a) * canvas.getWidth();
        float height = (dlaVar.e / cvaVar.b) * canvas.getHeight();
        float M = bm.M(5.0f);
        boolean z = dlaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (dlaVar.d / cvaVar.a) * canvas.getWidth();
        float height2 = (dlaVar.e / cvaVar.b) * canvas.getHeight();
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
        uka ukaVar = this.h;
        if (ukaVar != null) {
            float f = ukaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - ukaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - ukaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                uka ukaVar2 = this.h;
                fArr[0] = cos + ukaVar2.b;
                fArr[1] = ((float) js8.d(d, fArr[1], sin)) + ukaVar2.c;
            }
        }
    }

    public final void e() {
        uka ukaVar;
        si9 si9Var = this.a;
        if (si9Var != null && si9Var.getPainting() != null && (ukaVar = this.h) != null) {
            ukaVar.f = si9Var.getCurrentWeight();
            i58 painting = si9Var.getPainting();
            uka ukaVar2 = this.h;
            int currentColor = si9Var.getCurrentColor();
            if (ukaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new yb5(painting, ukaVar2, currentColor, (byte) 24));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            ri9 ri9Var = si9Var.a;
            if (ri9Var != null) {
                ri9Var.u();
            }
            si9Var.e.z = true;
        }
    }
}
