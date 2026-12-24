package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class j39 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final gxf p;
    public final m45 a;
    public final l45 b;
    public final sm0 c;
    public final sm0 d;
    public final sm0 e;
    public final v55 f;
    public final sm0 g;
    public final oj9 h = new oj9(0, false);
    public final oj9 i = new oj9(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.65f);
        bm.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new gxf((byte) 23);
    }

    public j39(x45 x45Var, oh0 oh0Var) {
        l45 l45Var;
        if (Build.VERSION.SDK_INT >= 31) {
            oh0Var.m = true;
            m45 m45Var = oh0Var.h;
            this.a = m45Var;
            if (m45Var != null) {
                l45Var = m45Var.d(4);
            } else {
                l45Var = null;
            }
            this.b = l45Var;
        } else {
            this.a = null;
            this.b = null;
        }
        p55 i39Var = new i39(this, null);
        p55 i39Var2 = new i39(this, new h39(oh0Var.c));
        this.c = a(x45Var, i39Var);
        sm0 a = a(x45Var, i39Var2);
        this.d = a;
        a.k = true;
        v55 v55Var = new v55(i39Var2, new h39(oh0Var.g));
        this.f = v55Var;
        sm0 a2 = a(x45Var, v55Var);
        this.e = a2;
        a2.k = true;
        this.g = a(x45Var, new h39(oh0Var.c));
    }

    public final sm0 a(x45 x45Var, p55 p55Var) {
        sm0 sm0Var = new sm0(p55Var, p55Var, p55Var);
        sm0Var.j = x45Var;
        sm0Var.g = this.h;
        sm0Var.f = this.i;
        return sm0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((qm0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        m45 m45Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (m45Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = n;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = bm.V1(fArr[i], o[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (m45Var.k != colorMatrixColorFilter) {
                    m45Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < m45Var.b; i2++) {
                        ((k45) m45Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
