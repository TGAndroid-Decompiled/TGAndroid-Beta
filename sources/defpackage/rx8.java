package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class rx8 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final bj5 p;
    public final y25 a;
    public final x25 b;
    public final en0 c;
    public final en0 d;
    public final en0 e;
    public final h45 f;
    public final en0 g;
    public final ed9 h = new ed9(0, false);
    public final ed9 i = new ed9(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        pm.i(colorMatrix, 0.65f);
        pm.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new bj5((byte) 25);
    }

    public rx8(j35 j35Var, xh0 xh0Var) {
        x25 x25Var;
        if (Build.VERSION.SDK_INT >= 31) {
            xh0Var.m = true;
            y25 y25Var = xh0Var.h;
            this.a = y25Var;
            if (y25Var != null) {
                x25Var = y25Var.d(4);
            } else {
                x25Var = null;
            }
            this.b = x25Var;
        } else {
            this.a = null;
            this.b = null;
        }
        b45 qx8Var = new qx8(this, null);
        b45 qx8Var2 = new qx8(this, new px8(xh0Var.c));
        this.c = a(j35Var, qx8Var);
        en0 a = a(j35Var, qx8Var2);
        this.d = a;
        a.k = true;
        h45 h45Var = new h45(qx8Var2, new px8(xh0Var.g));
        this.f = h45Var;
        en0 a2 = a(j35Var, h45Var);
        this.e = a2;
        a2.k = true;
        this.g = a(j35Var, new px8(xh0Var.c));
    }

    public final en0 a(j35 j35Var, b45 b45Var) {
        en0 en0Var = new en0(b45Var, b45Var, b45Var);
        en0Var.j = j35Var;
        en0Var.g = this.h;
        en0Var.f = this.i;
        return en0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((cn0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        y25 y25Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (y25Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = n;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = pm.V1(fArr[i], o[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (y25Var.k != colorMatrixColorFilter) {
                    y25Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < y25Var.b; i2++) {
                        ((w25) y25Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
