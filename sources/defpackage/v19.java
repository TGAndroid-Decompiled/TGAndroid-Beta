package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class v19 {
    public static final float[] p = new ColorMatrix().getArray();
    public static final float[] q;
    public static final utf r;
    public final a45 a;
    public final z35 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final j55 f;
    public final tm0 g;
    public final qh9 h = new qh9(0, false);
    public final qh9 i = new qh9(0, false);
    public int j;
    public boolean k;
    public kx8 l;
    public float m;
    public float n;
    public float o;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.65f);
        bm.o2(colorMatrix, 0.5f);
        q = colorMatrix.getArray();
        r = new utf((byte) 23);
    }

    public v19(l45 l45Var, oh0 oh0Var) {
        z35 z35Var;
        if (Build.VERSION.SDK_INT >= 31) {
            oh0Var.m = true;
            a45 a45Var = oh0Var.h;
            this.a = a45Var;
            if (a45Var != null) {
                z35Var = a45Var.d(4);
            } else {
                z35Var = null;
            }
            this.b = z35Var;
        } else {
            this.a = null;
            this.b = null;
        }
        d55 u19Var = new u19(this, null);
        d55 u19Var2 = new u19(this, new t19(oh0Var.c));
        this.c = a(l45Var, u19Var);
        tm0 a = a(l45Var, u19Var2);
        this.d = a;
        a.k = true;
        j55 j55Var = new j55(u19Var2, new t19(oh0Var.g));
        this.f = j55Var;
        tm0 a2 = a(l45Var, j55Var);
        this.e = a2;
        a2.k = true;
        this.g = a(l45Var, new xt4(this, new t19(oh0Var.c), false, (byte) 19));
    }

    public final tm0 a(l45 l45Var, d55 d55Var) {
        tm0 tm0Var = new tm0(d55Var, d55Var, d55Var);
        tm0Var.j = l45Var;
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
        a45 a45Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.m != f) {
            this.m = f;
            if (Build.VERSION.SDK_INT >= 31 && (a45Var = this.a) != null) {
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
                if (a45Var.k != colorMatrixColorFilter) {
                    a45Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < a45Var.b; i2++) {
                        ((y35) a45Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
