package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class vga {
    public ee9 a;
    public yd9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public mga h;
    public float i;
    public float j;
    public uga k;
    public rga l;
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

    public final void b(Canvas canvas, jqa jqaVar, uga ugaVar) {
        Paint paint;
        Paint paint2;
        float width = (ugaVar.d / jqaVar.a) * canvas.getWidth();
        float height = (ugaVar.e / jqaVar.b) * canvas.getHeight();
        float M = hl.M(5.0f);
        boolean z = ugaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (ugaVar.d / jqaVar.a) * canvas.getWidth();
        float height2 = (ugaVar.e / jqaVar.b) * canvas.getHeight();
        float M2 = hl.M(5.0f);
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
        mga mgaVar = this.h;
        if (mgaVar != null) {
            float f = mgaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - mgaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - mgaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                mga mgaVar2 = this.h;
                fArr[0] = cos + mgaVar2.b;
                fArr[1] = ((float) tn8.d(d, fArr[1], sin)) + mgaVar2.c;
            }
        }
    }

    public final void e() {
        mga mgaVar;
        ee9 ee9Var = this.a;
        if (ee9Var != null && ee9Var.getPainting() != null && (mgaVar = this.h) != null) {
            mgaVar.f = ee9Var.getCurrentWeight();
            r08 painting = ee9Var.getPainting();
            mga mgaVar2 = this.h;
            int currentColor = ee9Var.getCurrentColor();
            if (mgaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new m85(painting, mgaVar2, currentColor, (byte) 21));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            de9 de9Var = ee9Var.a;
            if (de9Var != null) {
                de9Var.t();
            }
            ee9Var.e.z = true;
        }
    }
}
