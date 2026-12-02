package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class qia {
    public zf9 a;
    public tf9 b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public hia h;
    public float i;
    public float j;
    public pia k;
    public mia l;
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

    public final void b(Canvas canvas, gsa gsaVar, pia piaVar) {
        Paint paint;
        Paint paint2;
        float width = (piaVar.d / gsaVar.a) * canvas.getWidth();
        float height = (piaVar.e / gsaVar.b) * canvas.getHeight();
        float M = ol.M(5.0f);
        boolean z = piaVar.a;
        if (z) {
            paint = this.d;
        } else {
            paint = this.f;
        }
        canvas.drawCircle(width, height, M, paint);
        float width2 = (piaVar.d / gsaVar.a) * canvas.getWidth();
        float height2 = (piaVar.e / gsaVar.b) * canvas.getHeight();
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
        hia hiaVar = this.h;
        if (hiaVar != null) {
            float f = hiaVar.h;
            if (f != 0.0f) {
                float f2 = fArr[0] - hiaVar.b;
                fArr[0] = f2;
                fArr[1] = fArr[1] - hiaVar.c;
                if (z) {
                    i = -1;
                } else {
                    i = 1;
                }
                double d = f * i;
                float cos = (float) ((Math.cos(d) * f2) - (Math.sin(d) * fArr[1]));
                double sin = Math.sin(d) * fArr[0];
                hia hiaVar2 = this.h;
                fArr[0] = cos + hiaVar2.b;
                fArr[1] = ((float) op8.d(d, fArr[1], sin)) + hiaVar2.c;
            }
        }
    }

    public final void e() {
        hia hiaVar;
        zf9 zf9Var = this.a;
        if (zf9Var != null && zf9Var.getPainting() != null && (hiaVar = this.h) != null) {
            hiaVar.f = zf9Var.getCurrentWeight();
            m28 painting = zf9Var.getPainting();
            hia hiaVar2 = this.h;
            int currentColor = zf9Var.getCurrentColor();
            if (hiaVar2 != null) {
                if (painting.r != null) {
                    painting.f.f(new ea5(painting, hiaVar2, currentColor, (byte) 22));
                }
            } else {
                painting.getClass();
            }
            this.m.clear();
            this.n.clear();
            this.h = null;
            yf9 yf9Var = zf9Var.a;
            if (yf9Var != null) {
                yf9Var.v();
            }
            zf9Var.e.z = true;
        }
    }
}
