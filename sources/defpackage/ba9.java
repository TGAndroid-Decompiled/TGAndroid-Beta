package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class ba9 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final cyf p;
    public final z95 a;
    public final y95 b;
    public final ko0 c;
    public final ko0 d;
    public final ko0 e;
    public final ib5 f;
    public final ko0 g;
    public final hq9 h = new hq9(0, false);
    public final hq9 i = new hq9(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        cn.i(colorMatrix, 0.65f);
        cn.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new cyf((byte) 24);
    }

    public ba9(ka5 ka5Var, zi0 zi0Var) {
        y95 y95Var;
        if (Build.VERSION.SDK_INT >= 31) {
            zi0Var.m = true;
            z95 z95Var = zi0Var.h;
            this.a = z95Var;
            if (z95Var != null) {
                y95Var = z95Var.d(4);
            } else {
                y95Var = null;
            }
            this.b = y95Var;
        } else {
            this.a = null;
            this.b = null;
        }
        cb5 aa9Var = new aa9(this, null);
        cb5 aa9Var2 = new aa9(this, new z99(zi0Var.c));
        this.c = a(ka5Var, aa9Var);
        ko0 a = a(ka5Var, aa9Var2);
        this.d = a;
        a.k = true;
        ib5 ib5Var = new ib5(aa9Var2, new z99(zi0Var.g));
        this.f = ib5Var;
        ko0 a2 = a(ka5Var, ib5Var);
        this.e = a2;
        a2.k = true;
        this.g = a(ka5Var, new z99(zi0Var.c));
    }

    public final ko0 a(ka5 ka5Var, cb5 cb5Var) {
        ko0 ko0Var = new ko0(cb5Var, cb5Var, cb5Var);
        ko0Var.j = ka5Var;
        ko0Var.g = this.h;
        ko0Var.f = this.i;
        return ko0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((io0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        z95 z95Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (z95Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = n;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = cn.V1(fArr[i], o[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (z95Var.k != colorMatrixColorFilter) {
                    z95Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < z95Var.b; i2++) {
                        ((x95) z95Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
