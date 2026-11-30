package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class fw8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final jnf o;
    public final b05 a;
    public final a05 b;
    public final ll0 c;
    public final ll0 d;
    public final ll0 e;
    public final h15 f;
    public final gc9 g;
    public final gc9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        hl.i(colorMatrix, 0.65f);
        hl.m2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new jnf((byte) 23);
    }

    public fw8(n05 n05Var, eg0 eg0Var) {
        a05 a05Var;
        gc9 gc9Var = new gc9(0, false);
        this.g = gc9Var;
        gc9 gc9Var2 = new gc9(0, false);
        this.h = gc9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            eg0Var.l = true;
            b05 b05Var = eg0Var.g;
            this.a = b05Var;
            if (b05Var != null) {
                a05Var = b05Var.d(4);
            } else {
                a05Var = null;
            }
            this.b = a05Var;
        } else {
            this.a = null;
            this.b = null;
        }
        ew8 ew8Var = new ew8(this, null);
        ew8 ew8Var2 = new ew8(this, new dw8(eg0Var.c));
        ll0 ll0Var = new ll0(ew8Var, ew8Var, ew8Var);
        ll0Var.j = n05Var;
        ll0Var.g = gc9Var;
        ll0Var.f = gc9Var2;
        this.c = ll0Var;
        ll0 ll0Var2 = new ll0(ew8Var2, ew8Var2, ew8Var2);
        ll0Var2.j = n05Var;
        ll0Var2.g = gc9Var;
        ll0Var2.f = gc9Var2;
        this.d = ll0Var2;
        ll0Var2.k = true;
        h15 h15Var = new h15(ew8Var2, new dw8(eg0Var.f));
        this.f = h15Var;
        ll0 ll0Var3 = new ll0(h15Var, h15Var, h15Var);
        ll0Var3.j = n05Var;
        ll0Var3.g = gc9Var;
        ll0Var3.f = gc9Var2;
        this.e = ll0Var3;
        ll0Var3.k = true;
    }

    public final void a() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((jl0) it.next()).updateColors();
        }
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void b(float f) {
        b05 b05Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (b05Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = m;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = hl.S1(fArr[i], n[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (b05Var.k != colorMatrixColorFilter) {
                    b05Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < b05Var.b; i2++) {
                        ((zz4) b05Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
