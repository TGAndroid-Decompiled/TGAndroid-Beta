package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class ix8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final lof o;
    public final y05 a;
    public final x05 b;
    public final wl0 c;
    public final wl0 d;
    public final wl0 e;
    public final f25 f;
    public final kd9 g;
    public final kd9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        gl.i(colorMatrix, 0.65f);
        gl.m2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new lof((byte) 23);
    }

    public ix8(k15 k15Var, pg0 pg0Var) {
        x05 x05Var;
        kd9 kd9Var = new kd9(0, false);
        this.g = kd9Var;
        kd9 kd9Var2 = new kd9(0, false);
        this.h = kd9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            pg0Var.l = true;
            y05 y05Var = pg0Var.g;
            this.a = y05Var;
            if (y05Var != null) {
                x05Var = y05Var.d(4);
            } else {
                x05Var = null;
            }
            this.b = x05Var;
        } else {
            this.a = null;
            this.b = null;
        }
        hx8 hx8Var = new hx8(this, null);
        hx8 hx8Var2 = new hx8(this, new gx8(pg0Var.c));
        wl0 wl0Var = new wl0(hx8Var, hx8Var, hx8Var);
        wl0Var.j = k15Var;
        wl0Var.g = kd9Var;
        wl0Var.f = kd9Var2;
        this.c = wl0Var;
        wl0 wl0Var2 = new wl0(hx8Var2, hx8Var2, hx8Var2);
        wl0Var2.j = k15Var;
        wl0Var2.g = kd9Var;
        wl0Var2.f = kd9Var2;
        this.d = wl0Var2;
        wl0Var2.k = true;
        f25 f25Var = new f25(hx8Var2, new gx8(pg0Var.f));
        this.f = f25Var;
        wl0 wl0Var3 = new wl0(f25Var, f25Var, f25Var);
        wl0Var3.j = k15Var;
        wl0Var3.g = kd9Var;
        wl0Var3.f = kd9Var2;
        this.e = wl0Var3;
        wl0Var3.k = true;
    }

    public final void a() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((ul0) it.next()).updateColors();
        }
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void b(float f) {
        y05 y05Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (y05Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = m;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = gl.S1(fArr[i], n[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (y05Var.k != colorMatrixColorFilter) {
                    y05Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < y05Var.b; i2++) {
                        ((w05) y05Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
