package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class jx8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final mof o;
    public final x05 a;
    public final w05 b;
    public final wl0 c;
    public final wl0 d;
    public final wl0 e;
    public final e25 f;
    public final ld9 g;
    public final ld9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        gl.i(colorMatrix, 0.65f);
        gl.m2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new mof((byte) 23);
    }

    public jx8(j15 j15Var, pg0 pg0Var) {
        w05 w05Var;
        ld9 ld9Var = new ld9(0, false);
        this.g = ld9Var;
        ld9 ld9Var2 = new ld9(0, false);
        this.h = ld9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            pg0Var.l = true;
            x05 x05Var = pg0Var.g;
            this.a = x05Var;
            if (x05Var != null) {
                w05Var = x05Var.d(4);
            } else {
                w05Var = null;
            }
            this.b = w05Var;
        } else {
            this.a = null;
            this.b = null;
        }
        ix8 ix8Var = new ix8(this, null);
        ix8 ix8Var2 = new ix8(this, new hx8(pg0Var.c));
        wl0 wl0Var = new wl0(ix8Var, ix8Var, ix8Var);
        wl0Var.j = j15Var;
        wl0Var.g = ld9Var;
        wl0Var.f = ld9Var2;
        this.c = wl0Var;
        wl0 wl0Var2 = new wl0(ix8Var2, ix8Var2, ix8Var2);
        wl0Var2.j = j15Var;
        wl0Var2.g = ld9Var;
        wl0Var2.f = ld9Var2;
        this.d = wl0Var2;
        wl0Var2.k = true;
        e25 e25Var = new e25(ix8Var2, new hx8(pg0Var.f));
        this.f = e25Var;
        wl0 wl0Var3 = new wl0(e25Var, e25Var, e25Var);
        wl0Var3.j = j15Var;
        wl0Var3.g = ld9Var;
        wl0Var3.f = ld9Var2;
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
        x05 x05Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (x05Var = this.a) != null) {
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
                if (x05Var.k != colorMatrixColorFilter) {
                    x05Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < x05Var.b; i2++) {
                        ((v05) x05Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
