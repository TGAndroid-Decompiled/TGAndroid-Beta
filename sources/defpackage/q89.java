package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class q89 {
    public static final float[] p = new ColorMatrix().getArray();
    public static final float[] q;
    public static final pvf r;
    public final q85 a;
    public final p85 b;
    public final jn0 c;
    public final jn0 d;
    public final jn0 e;
    public final z95 f;
    public final jn0 g;
    public final oo9 h = new oo9(0, false);
    public final oo9 i = new oo9(0, false);
    public int j;
    public boolean k;
    public kf8 l;
    public float m;
    public float n;
    public float o;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        cm.i(colorMatrix, 0.65f);
        cm.o2(colorMatrix, 0.5f);
        q = colorMatrix.getArray();
        r = new pvf((byte) 24);
    }

    public q89(b95 b95Var, zh0 zh0Var) {
        p85 p85Var;
        if (Build.VERSION.SDK_INT >= 31) {
            zh0Var.m = true;
            q85 q85Var = zh0Var.h;
            this.a = q85Var;
            if (q85Var != null) {
                p85Var = q85Var.d(4);
            } else {
                p85Var = null;
            }
            this.b = p85Var;
        } else {
            this.a = null;
            this.b = null;
        }
        t95 p89Var = new p89(this, null);
        t95 p89Var2 = new p89(this, new o89(zh0Var.c));
        this.c = a(b95Var, p89Var);
        jn0 a = a(b95Var, p89Var2);
        this.d = a;
        a.k = true;
        z95 z95Var = new z95(p89Var2, new o89(zh0Var.g));
        this.f = z95Var;
        jn0 a2 = a(b95Var, z95Var);
        this.e = a2;
        a2.k = true;
        this.g = a(b95Var, new lu4(this, new o89(zh0Var.c), false, (byte) 22));
    }

    public final jn0 a(b95 b95Var, t95 t95Var) {
        jn0 jn0Var = new jn0(t95Var, t95Var, t95Var);
        jn0Var.j = b95Var;
        jn0Var.g = this.h;
        jn0Var.f = this.i;
        return jn0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((hn0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        q85 q85Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.m != f) {
            this.m = f;
            if (Build.VERSION.SDK_INT >= 31 && (q85Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = p;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = cm.U1(fArr[i], q[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (q85Var.k != colorMatrixColorFilter) {
                    q85Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < q85Var.b; i2++) {
                        ((o85) q85Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
