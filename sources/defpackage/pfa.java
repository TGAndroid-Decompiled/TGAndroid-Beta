package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class pfa {
    public xc9 a;
    public rc9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public gfa h;
    public float i;
    public float j;
    public ofa k;
    public lfa l;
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

    public final void b(Canvas canvas, cpa cpaVar, ofa ofaVar) {
        Paint paint;
        Paint paint2;
        float width = (ofaVar.d / cpaVar.a) * canvas.getWidth();
        float height = (ofaVar.e / cpaVar.b) * canvas.getHeight();
        float M = gl.M(5.0f);
        boolean z = ofaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (ofaVar.d / cpaVar.a) * canvas.getWidth();
        float height2 = (ofaVar.e / cpaVar.b) * canvas.getHeight();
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
        gfa gfaVar = this.h;
        if (gfaVar != null) {
            float f = gfaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - gfaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - gfaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                gfa gfaVar2 = this.h;
                fArr[0] = cos + gfaVar2.b;
                fArr[1] = ((float) km8.d(d, fArr[1], sin)) + gfaVar2.c;
            }
        }
    }

    public final void e() {
        gfa gfaVar;
        xc9 xc9Var = this.a;
        if (xc9Var != null && xc9Var.getPainting() != null && (gfaVar = this.h) != null) {
            gfaVar.f = xc9Var.getCurrentWeight();
            kz7 painting = xc9Var.getPainting();
            gfa gfaVar2 = this.h;
            int currentColor = xc9Var.getCurrentColor();
            if (gfaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new i75(painting, gfaVar2, currentColor, (byte) 21));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            wc9 wc9Var = xc9Var.a;
            if (wc9Var != null) {
                wc9Var.v();
            }
            xc9Var.e.z = true;
        }
    }
}
