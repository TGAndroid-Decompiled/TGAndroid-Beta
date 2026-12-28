package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class d19 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final kl2 p;
    public final r55 a;
    public final q55 b;
    public final kn0 c;
    public final kn0 d;
    public final kn0 e;
    public final a75 f;
    public final kn0 g;
    public final wg9 h = new wg9(0, false);
    public final wg9 i = new wg9(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        nm.i(colorMatrix, 0.65f);
        nm.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new kl2((byte) 25);
    }

    public d19(c65 c65Var, di0 di0Var) {
        q55 q55Var;
        if (Build.VERSION.SDK_INT >= 31) {
            di0Var.m = true;
            r55 r55Var = di0Var.h;
            this.a = r55Var;
            if (r55Var != null) {
                q55Var = r55Var.d(4);
            } else {
                q55Var = null;
            }
            this.b = q55Var;
        } else {
            this.a = null;
            this.b = null;
        }
        u65 c19Var = new c19(this, null);
        u65 c19Var2 = new c19(this, new b19(di0Var.c));
        this.c = a(c65Var, c19Var);
        kn0 a = a(c65Var, c19Var2);
        this.d = a;
        a.k = true;
        a75 a75Var = new a75(c19Var2, new b19(di0Var.g));
        this.f = a75Var;
        kn0 a2 = a(c65Var, a75Var);
        this.e = a2;
        a2.k = true;
        this.g = a(c65Var, new b19(di0Var.c));
    }

    public final kn0 a(c65 c65Var, u65 u65Var) {
        kn0 kn0Var = new kn0(u65Var, u65Var, u65Var);
        kn0Var.j = c65Var;
        kn0Var.g = this.h;
        kn0Var.f = this.i;
        return kn0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((in0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        r55 r55Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (r55Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = n;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = nm.V1(fArr[i], o[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (r55Var.k != colorMatrixColorFilter) {
                    r55Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < r55Var.b; i2++) {
                        ((p55) r55Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
