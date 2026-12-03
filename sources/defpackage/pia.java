package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class pia {
    public yf9 a;
    public sf9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public gia h;
    public float i;
    public float j;
    public oia k;
    public lia l;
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

    public final void b(Canvas canvas, fsa fsaVar, oia oiaVar) {
        Paint paint;
        Paint paint2;
        float width = (oiaVar.d / fsaVar.a) * canvas.getWidth();
        float height = (oiaVar.e / fsaVar.b) * canvas.getHeight();
        float M = ol.M(5.0f);
        boolean z = oiaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (oiaVar.d / fsaVar.a) * canvas.getWidth();
        float height2 = (oiaVar.e / fsaVar.b) * canvas.getHeight();
        float M2 = ol.M(5.0f);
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
        gia giaVar = this.h;
        if (giaVar != null) {
            float f = giaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - giaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - giaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                gia giaVar2 = this.h;
                fArr[0] = cos + giaVar2.b;
                fArr[1] = ((float) np8.d(d, fArr[1], sin)) + giaVar2.c;
            }
        }
    }

    public final void e() {
        gia giaVar;
        yf9 yf9Var = this.a;
        if (yf9Var != null && yf9Var.getPainting() != null && (giaVar = this.h) != null) {
            giaVar.f = yf9Var.getCurrentWeight();
            l28 painting = yf9Var.getPainting();
            gia giaVar2 = this.h;
            int currentColor = yf9Var.getCurrentColor();
            if (giaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new da5(painting, giaVar2, currentColor, (byte) 22));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            xf9 xf9Var = yf9Var.a;
            if (xf9Var != null) {
                xf9Var.v();
            }
            yf9Var.e.z = true;
        }
    }
}
