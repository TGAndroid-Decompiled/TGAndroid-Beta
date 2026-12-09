package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class a19 {
    public static final float[] p = new ColorMatrix().getArray();
    public static final float[] q;
    public static final zrf r;
    public final m35 a;
    public final l35 b;
    public final sm0 c;
    public final sm0 d;
    public final sm0 e;
    public final t45 f;
    public final sm0 g;
    public final ug9 h = new ug9(0, false);
    public final ug9 i = new ug9(0, false);
    public int j;
    public boolean k;
    public wl8 l;
    public float m;
    public float n;
    public float o;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.65f);
        bm.o2(colorMatrix, 0.5f);
        q = colorMatrix.getArray();
        r = new zrf((byte) 23);
    }

    public a19(y35 y35Var, nh0 nh0Var) {
        l35 l35Var;
        if (Build.VERSION.SDK_INT >= 31) {
            nh0Var.m = true;
            m35 m35Var = nh0Var.h;
            this.a = m35Var;
            if (m35Var != null) {
                l35Var = m35Var.d(4);
            } else {
                l35Var = null;
            }
            this.b = l35Var;
        } else {
            this.a = null;
            this.b = null;
        }
        q45 z09Var = new z09(this, null);
        q45 z09Var2 = new z09(this, new y09(nh0Var.c));
        this.c = a(y35Var, z09Var);
        sm0 a = a(y35Var, z09Var2);
        this.d = a;
        a.k = true;
        t45 t45Var = new t45(z09Var2, new y09(nh0Var.g));
        this.f = t45Var;
        sm0 a2 = a(y35Var, t45Var);
        this.e = a2;
        a2.k = true;
        this.g = a(y35Var, new kt4(this, new y09(nh0Var.c), false, (byte) 19));
    }

    public final sm0 a(y35 y35Var, q45 q45Var) {
        sm0 sm0Var = new sm0(q45Var, q45Var, q45Var);
        sm0Var.j = y35Var;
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
        m35 m35Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.m != f) {
            this.m = f;
            if (Build.VERSION.SDK_INT >= 31 && (m35Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = p;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = bm.U1(fArr[i], q[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (m35Var.k != colorMatrixColorFilter) {
                    m35Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < m35Var.b; i2++) {
                        ((k35) m35Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
