package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class fna {
    public mk9 a;
    public gk9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public vma h;
    public float i;
    public float j;
    public ena k;
    public bna l;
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

    public final void b(Canvas canvas, owa owaVar, ena enaVar) {
        Paint paint;
        Paint paint2;
        float width = (enaVar.d / owaVar.a) * canvas.getWidth();
        float height = (enaVar.e / owaVar.b) * canvas.getHeight();
        float M = nm.M(5.0f);
        boolean z = enaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (enaVar.d / owaVar.a) * canvas.getWidth();
        float height2 = (enaVar.e / owaVar.b) * canvas.getHeight();
        float M2 = nm.M(5.0f);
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
        vma vmaVar = this.h;
        if (vmaVar != null) {
            float f = vmaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - vmaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - vmaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                vma vmaVar2 = this.h;
                fArr[0] = cos + vmaVar2.b;
                fArr[1] = ((float) nu8.d(d, fArr[1], sin)) + vmaVar2.c;
            }
        }
    }

    public final void e() {
        vma vmaVar;
        mk9 mk9Var = this.a;
        if (mk9Var != null && mk9Var.getPainting() != null && (vmaVar = this.h) != null) {
            vmaVar.f = mk9Var.getCurrentWeight();
            a88 painting = mk9Var.getPainting();
            vma vmaVar2 = this.h;
            int currentColor = mk9Var.getCurrentColor();
            if (vmaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new nb5(painting, vmaVar2, currentColor, (byte) 24));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            lk9 lk9Var = mk9Var.a;
            if (lk9Var != null) {
                lk9Var.G();
            }
            mk9Var.e.z = true;
        }
    }
}
