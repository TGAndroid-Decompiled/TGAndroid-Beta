package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class sz8 {
    public static final float[] p = new ColorMatrix().getArray();
    public static final float[] q;
    public static final grf r;
    public final h25 a;
    public final g25 b;
    public final nm0 c;
    public final nm0 d;
    public final nm0 e;
    public final o35 f;
    public final nm0 g;
    public final qf9 h = new qf9(0, false);
    public final qf9 i = new qf9(0, false);
    public int j;
    public boolean k;
    public kt4 l;
    public float m;
    public float n;
    public float o;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        ul.i(colorMatrix, 0.65f);
        ul.n2(colorMatrix, 0.5f);
        q = colorMatrix.getArray();
        r = new grf((byte) 23);
    }

    public sz8(t25 t25Var, hh0 hh0Var) {
        g25 g25Var;
        if (Build.VERSION.SDK_INT >= 31) {
            hh0Var.l = true;
            h25 h25Var = hh0Var.g;
            this.a = h25Var;
            if (h25Var != null) {
                g25Var = h25Var.d(4);
            } else {
                g25Var = null;
            }
            this.b = g25Var;
        } else {
            this.a = null;
            this.b = null;
        }
        l35 rz8Var = new rz8(this, null);
        l35 rz8Var2 = new rz8(this, new qz8(hh0Var.c));
        this.c = a(t25Var, rz8Var);
        nm0 a = a(t25Var, rz8Var2);
        this.d = a;
        a.k = true;
        o35 o35Var = new o35(rz8Var2, new qz8(hh0Var.f));
        this.f = o35Var;
        nm0 a2 = a(t25Var, o35Var);
        this.e = a2;
        a2.k = true;
        this.g = a(t25Var, new et4(this, new qz8(hh0Var.c), false, (byte) 19));
    }

    public final nm0 a(t25 t25Var, l35 l35Var) {
        nm0 nm0Var = new nm0(l35Var, l35Var, l35Var);
        nm0Var.j = t25Var;
        nm0Var.g = this.h;
        nm0Var.f = this.i;
        return nm0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((lm0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        h25 h25Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.m != f) {
            this.m = f;
            if (Build.VERSION.SDK_INT >= 31 && (h25Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = p;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = ul.T1(fArr[i], q[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (h25Var.k != colorMatrixColorFilter) {
                    h25Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < h25Var.b; i2++) {
                        ((f25) h25Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
