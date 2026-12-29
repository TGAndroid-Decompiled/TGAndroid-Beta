package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class u29 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final ll2 p;
    public final s55 a;
    public final r55 b;
    public final kn0 c;
    public final kn0 d;
    public final kn0 e;
    public final b75 f;
    public final kn0 g;
    public final oi9 h = new oi9(0, false);
    public final oi9 i = new oi9(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        nm.i(colorMatrix, 0.65f);
        nm.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new ll2((byte) 25);
    }

    public u29(d65 d65Var, di0 di0Var) {
        r55 r55Var;
        if (Build.VERSION.SDK_INT >= 31) {
            di0Var.m = true;
            s55 s55Var = di0Var.h;
            this.a = s55Var;
            if (s55Var != null) {
                r55Var = s55Var.d(4);
            } else {
                r55Var = null;
            }
            this.b = r55Var;
        } else {
            this.a = null;
            this.b = null;
        }
        v65 t29Var = new t29(this, null);
        v65 t29Var2 = new t29(this, new s29(di0Var.c));
        this.c = a(d65Var, t29Var);
        kn0 a = a(d65Var, t29Var2);
        this.d = a;
        a.k = true;
        b75 b75Var = new b75(t29Var2, new s29(di0Var.g));
        this.f = b75Var;
        kn0 a2 = a(d65Var, b75Var);
        this.e = a2;
        a2.k = true;
        this.g = a(d65Var, new s29(di0Var.c));
    }

    public final kn0 a(d65 d65Var, v65 v65Var) {
        kn0 kn0Var = new kn0(v65Var, v65Var, v65Var);
        kn0Var.j = d65Var;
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
        s55 s55Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (s55Var = this.a) != null) {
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
                if (s55Var.k != colorMatrixColorFilter) {
                    s55Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < s55Var.b; i2++) {
                        ((q55) s55Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
