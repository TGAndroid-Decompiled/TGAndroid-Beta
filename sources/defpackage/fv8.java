package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class fv8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final dmf o;
    public final c05 a;
    public final b05 b;
    public final lm0 c;
    public final lm0 d;
    public final lm0 e;
    public final i15 f;
    public final jb9 g;
    public final jb9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        hm.i(colorMatrix, 0.65f);
        hm.l2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new dmf((byte) 23);
    }

    public fv8(o05 o05Var, fh0 fh0Var) {
        b05 b05Var;
        jb9 jb9Var = new jb9(0, false);
        this.g = jb9Var;
        jb9 jb9Var2 = new jb9(0, false);
        this.h = jb9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            fh0Var.l = true;
            c05 c05Var = fh0Var.g;
            this.a = c05Var;
            if (c05Var != null) {
                b05Var = c05Var.d(4);
            } else {
                b05Var = null;
            }
            this.b = b05Var;
        } else {
            this.a = null;
            this.b = null;
        }
        ev8 ev8Var = new ev8(this, null);
        ev8 ev8Var2 = new ev8(this, new dv8(fh0Var.c));
        lm0 lm0Var = new lm0(ev8Var, ev8Var, ev8Var);
        lm0Var.j = o05Var;
        lm0Var.g = jb9Var;
        lm0Var.f = jb9Var2;
        this.c = lm0Var;
        lm0 lm0Var2 = new lm0(ev8Var2, ev8Var2, ev8Var2);
        lm0Var2.j = o05Var;
        lm0Var2.g = jb9Var;
        lm0Var2.f = jb9Var2;
        this.d = lm0Var2;
        lm0Var2.k = true;
        i15 i15Var = new i15(ev8Var2, new dv8(fh0Var.f));
        this.f = i15Var;
        lm0 lm0Var3 = new lm0(i15Var, i15Var, i15Var);
        lm0Var3.j = o05Var;
        lm0Var3.g = jb9Var;
        lm0Var3.f = jb9Var2;
        this.e = lm0Var3;
        lm0Var3.k = true;
    }

    public final void a() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((jm0) it.next()).updateColors();
        }
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void b(float f) {
        c05 c05Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (c05Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = m;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = hm.R1(fArr[i], n[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (c05Var.k != colorMatrixColorFilter) {
                    c05Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < c05Var.b; i2++) {
                        ((a05) c05Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
