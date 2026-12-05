package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class iz8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final arf o;
    public final b25 a;
    public final a25 b;
    public final jm0 c;
    public final jm0 d;
    public final jm0 e;
    public final i35 f;
    public final gf9 g;
    public final gf9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        pl.i(colorMatrix, 0.65f);
        pl.n2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new arf((byte) 23);
    }

    public iz8(n25 n25Var, dh0 dh0Var) {
        a25 a25Var;
        gf9 gf9Var = new gf9(0, false);
        this.g = gf9Var;
        gf9 gf9Var2 = new gf9(0, false);
        this.h = gf9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            dh0Var.l = true;
            b25 b25Var = dh0Var.g;
            this.a = b25Var;
            if (b25Var != null) {
                a25Var = b25Var.d(4);
            } else {
                a25Var = null;
            }
            this.b = a25Var;
        } else {
            this.a = null;
            this.b = null;
        }
        hz8 hz8Var = new hz8(this, null);
        hz8 hz8Var2 = new hz8(this, new gz8(dh0Var.c));
        jm0 jm0Var = new jm0(hz8Var, hz8Var, hz8Var);
        jm0Var.j = n25Var;
        jm0Var.g = gf9Var;
        jm0Var.f = gf9Var2;
        this.c = jm0Var;
        jm0 jm0Var2 = new jm0(hz8Var2, hz8Var2, hz8Var2);
        jm0Var2.j = n25Var;
        jm0Var2.g = gf9Var;
        jm0Var2.f = gf9Var2;
        this.d = jm0Var2;
        jm0Var2.k = true;
        i35 i35Var = new i35(hz8Var2, new gz8(dh0Var.f));
        this.f = i35Var;
        jm0 jm0Var3 = new jm0(i35Var, i35Var, i35Var);
        jm0Var3.j = n25Var;
        jm0Var3.g = gf9Var;
        jm0Var3.f = gf9Var2;
        this.e = jm0Var3;
        jm0Var3.k = true;
    }

    public final void a() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((hm0) it.next()).updateColors();
        }
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void b(float f) {
        b25 b25Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (b25Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = m;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = pl.T1(fArr[i], n[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (b25Var.k != colorMatrixColorFilter) {
                    b25Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < b25Var.b; i2++) {
                        ((z15) b25Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
