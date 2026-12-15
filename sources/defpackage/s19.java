package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class s19 {
    public static final float[] p = new ColorMatrix().getArray();
    public static final float[] q;
    public static final ktf r;
    public final y35 a;
    public final x35 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final h55 f;
    public final tm0 g;
    public final nh9 h = new nh9(0, false);
    public final nh9 i = new nh9(0, false);
    public int j;
    public boolean k;
    public hx8 l;
    public float m;
    public float n;
    public float o;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.65f);
        bm.o2(colorMatrix, 0.5f);
        q = colorMatrix.getArray();
        r = new ktf((byte) 23);
    }

    public s19(j45 j45Var, oh0 oh0Var) {
        x35 x35Var;
        if (Build.VERSION.SDK_INT >= 31) {
            oh0Var.m = true;
            y35 y35Var = oh0Var.h;
            this.a = y35Var;
            if (y35Var != null) {
                x35Var = y35Var.d(4);
            } else {
                x35Var = null;
            }
            this.b = x35Var;
        } else {
            this.a = null;
            this.b = null;
        }
        b55 r19Var = new r19(this, null);
        b55 r19Var2 = new r19(this, new q19(oh0Var.c));
        this.c = a(j45Var, r19Var);
        tm0 a = a(j45Var, r19Var2);
        this.d = a;
        a.k = true;
        h55 h55Var = new h55(r19Var2, new q19(oh0Var.g));
        this.f = h55Var;
        tm0 a2 = a(j45Var, h55Var);
        this.e = a2;
        a2.k = true;
        this.g = a(j45Var, new vt4(this, new q19(oh0Var.c), false, (byte) 19));
    }

    public final tm0 a(j45 j45Var, b55 b55Var) {
        tm0 tm0Var = new tm0(b55Var, b55Var, b55Var);
        tm0Var.j = j45Var;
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
        y35 y35Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.m != f) {
            this.m = f;
            if (Build.VERSION.SDK_INT >= 31 && (y35Var = this.a) != null) {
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
                if (y35Var.k != colorMatrixColorFilter) {
                    y35Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < y35Var.b; i2++) {
                        ((w35) y35Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
