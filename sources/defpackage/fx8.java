package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class fx8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final iof o;
    public final x05 a;
    public final w05 b;
    public final wl0 c;
    public final wl0 d;
    public final wl0 e;
    public final e25 f;
    public final hd9 g;
    public final hd9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        gl.i(colorMatrix, 0.65f);
        gl.m2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new iof((byte) 23);
    }

    public fx8(j15 j15Var, pg0 pg0Var) {
        w05 w05Var;
        hd9 hd9Var = new hd9(0, false);
        this.g = hd9Var;
        hd9 hd9Var2 = new hd9(0, false);
        this.h = hd9Var2;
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
        ex8 ex8Var = new ex8(this, null);
        ex8 ex8Var2 = new ex8(this, new dx8(pg0Var.c));
        wl0 wl0Var = new wl0(ex8Var, ex8Var, ex8Var);
        wl0Var.j = j15Var;
        wl0Var.g = hd9Var;
        wl0Var.f = hd9Var2;
        this.c = wl0Var;
        wl0 wl0Var2 = new wl0(ex8Var2, ex8Var2, ex8Var2);
        wl0Var2.j = j15Var;
        wl0Var2.g = hd9Var;
        wl0Var2.f = hd9Var2;
        this.d = wl0Var2;
        wl0Var2.k = true;
        e25 e25Var = new e25(ex8Var2, new dx8(pg0Var.f));
        this.f = e25Var;
        wl0 wl0Var3 = new wl0(e25Var, e25Var, e25Var);
        wl0Var3.j = j15Var;
        wl0Var3.g = hd9Var;
        wl0Var3.f = hd9Var2;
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
