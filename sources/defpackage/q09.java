package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class q09 {
    public static final float[] p = new ColorMatrix().getArray();
    public static final float[] q;
    public static final rrf r;
    public final m35 a;
    public final l35 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final t45 f;
    public final tm0 g;
    public final lg9 h = new lg9(0, false);
    public final lg9 i = new lg9(0, false);
    public int j;
    public boolean k;
    public tf8 l;
    public float m;
    public float n;
    public float o;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        am.i(colorMatrix, 0.65f);
        am.o2(colorMatrix, 0.5f);
        q = colorMatrix.getArray();
        r = new rrf((byte) 23);
    }

    public q09(y35 y35Var, oh0 oh0Var) {
        l35 l35Var;
        if (Build.VERSION.SDK_INT >= 31) {
            oh0Var.m = true;
            m35 m35Var = oh0Var.h;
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
        q45 p09Var = new p09(this, null);
        q45 p09Var2 = new p09(this, new o09(oh0Var.c));
        this.c = a(y35Var, p09Var);
        tm0 a = a(y35Var, p09Var2);
        this.d = a;
        a.k = true;
        t45 t45Var = new t45(p09Var2, new o09(oh0Var.g));
        this.f = t45Var;
        tm0 a2 = a(y35Var, t45Var);
        this.e = a2;
        a2.k = true;
        this.g = a(y35Var, new it4(this, new o09(oh0Var.c), false, (byte) 19));
    }

    public final tm0 a(y35 y35Var, q45 q45Var) {
        tm0 tm0Var = new tm0(q45Var, q45Var, q45Var);
        tm0Var.j = y35Var;
        tm0Var.g = this.h;
        tm0Var.f = this.i;
        return tm0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((rm0) it.next()).updateColors();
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
                        fArr2[i] = am.U1(fArr[i], q[i], f);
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
