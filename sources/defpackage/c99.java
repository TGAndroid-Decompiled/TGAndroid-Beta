package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class c99 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final twf p;
    public final x95 a;
    public final w95 b;
    public final jo0 c;
    public final jo0 d;
    public final jo0 e;
    public final gb5 f;
    public final jo0 g;
    public final hp9 h = new hp9(0, false);
    public final hp9 i = new hp9(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        cn.i(colorMatrix, 0.65f);
        cn.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new twf((byte) 24);
    }

    public c99(ia5 ia5Var, zi0 zi0Var) {
        w95 w95Var;
        if (Build.VERSION.SDK_INT >= 31) {
            zi0Var.m = true;
            x95 x95Var = zi0Var.h;
            this.a = x95Var;
            if (x95Var != null) {
                w95Var = x95Var.d(4);
            } else {
                w95Var = null;
            }
            this.b = w95Var;
        } else {
            this.a = null;
            this.b = null;
        }
        ab5 b99Var = new b99(this, null);
        ab5 b99Var2 = new b99(this, new a99(zi0Var.c));
        this.c = a(ia5Var, b99Var);
        jo0 a = a(ia5Var, b99Var2);
        this.d = a;
        a.k = true;
        gb5 gb5Var = new gb5(b99Var2, new a99(zi0Var.g));
        this.f = gb5Var;
        jo0 a2 = a(ia5Var, gb5Var);
        this.e = a2;
        a2.k = true;
        this.g = a(ia5Var, new a99(zi0Var.c));
    }

    public final jo0 a(ia5 ia5Var, ab5 ab5Var) {
        jo0 jo0Var = new jo0(ab5Var, ab5Var, ab5Var);
        jo0Var.j = ia5Var;
        jo0Var.g = this.h;
        jo0Var.f = this.i;
        return jo0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((ho0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        x95 x95Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (x95Var = this.a) != null) {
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
                if (x95Var.k != colorMatrixColorFilter) {
                    x95Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < x95Var.b; i2++) {
                        ((v95) x95Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
