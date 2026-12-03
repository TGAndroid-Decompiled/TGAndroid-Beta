package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class by8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final lpf o;
    public final t15 a;
    public final s15 b;
    public final jm0 c;
    public final jm0 d;
    public final jm0 e;
    public final a35 f;
    public final be9 g;
    public final be9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        pl.i(colorMatrix, 0.65f);
        pl.n2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new lpf((byte) 23);
    }

    public by8(f25 f25Var, dh0 dh0Var) {
        s15 s15Var;
        be9 be9Var = new be9(0, false);
        this.g = be9Var;
        be9 be9Var2 = new be9(0, false);
        this.h = be9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            dh0Var.l = true;
            t15 t15Var = dh0Var.g;
            this.a = t15Var;
            if (t15Var != null) {
                s15Var = t15Var.d(4);
            } else {
                s15Var = null;
            }
            this.b = s15Var;
        } else {
            this.a = null;
            this.b = null;
        }
        ay8 ay8Var = new ay8(this, null);
        ay8 ay8Var2 = new ay8(this, new zx8(dh0Var.c));
        jm0 jm0Var = new jm0(ay8Var, ay8Var, ay8Var);
        jm0Var.j = f25Var;
        jm0Var.g = be9Var;
        jm0Var.f = be9Var2;
        this.c = jm0Var;
        jm0 jm0Var2 = new jm0(ay8Var2, ay8Var2, ay8Var2);
        jm0Var2.j = f25Var;
        jm0Var2.g = be9Var;
        jm0Var2.f = be9Var2;
        this.d = jm0Var2;
        jm0Var2.k = true;
        a35 a35Var = new a35(ay8Var2, new zx8(dh0Var.f));
        this.f = a35Var;
        jm0 jm0Var3 = new jm0(a35Var, a35Var, a35Var);
        jm0Var3.j = f25Var;
        jm0Var3.g = be9Var;
        jm0Var3.f = be9Var2;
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
        t15 t15Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (t15Var = this.a) != null) {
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
                if (t15Var.k != colorMatrixColorFilter) {
                    t15Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < t15Var.b; i2++) {
                        ((r15) t15Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
