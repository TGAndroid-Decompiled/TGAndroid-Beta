package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
public final class ay8 {
    public static final float[] m = new ColorMatrix().getArray();
    public static final float[] n;
    public static final mpf o;
    public final s15 a;
    public final r15 b;
    public final im0 c;
    public final im0 d;
    public final im0 e;
    public final z25 f;
    public final be9 g;
    public final be9 h;
    public int i;
    public boolean j;
    public float k;
    public float l;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        ol.i(colorMatrix, 0.65f);
        ol.m2(colorMatrix, 0.5f);
        n = colorMatrix.getArray();
        o = new mpf((byte) 23);
    }

    public ay8(e25 e25Var, ch0 ch0Var) {
        r15 r15Var;
        be9 be9Var = new be9(0, false);
        this.g = be9Var;
        be9 be9Var2 = new be9(0, false);
        this.h = be9Var2;
        if (Build.VERSION.SDK_INT >= 31) {
            ch0Var.l = true;
            s15 s15Var = ch0Var.g;
            this.a = s15Var;
            if (s15Var != null) {
                r15Var = s15Var.d(4);
            } else {
                r15Var = null;
            }
            this.b = r15Var;
        } else {
            this.a = null;
            this.b = null;
        }
        zx8 zx8Var = new zx8(this, null);
        zx8 zx8Var2 = new zx8(this, new yx8(ch0Var.c));
        im0 im0Var = new im0(zx8Var, zx8Var, zx8Var);
        im0Var.j = e25Var;
        im0Var.g = be9Var;
        im0Var.f = be9Var2;
        this.c = im0Var;
        im0 im0Var2 = new im0(zx8Var2, zx8Var2, zx8Var2);
        im0Var2.j = e25Var;
        im0Var2.g = be9Var;
        im0Var2.f = be9Var2;
        this.d = im0Var2;
        im0Var2.k = true;
        z25 z25Var = new z25(zx8Var2, new yx8(ch0Var.f));
        this.f = z25Var;
        im0 im0Var3 = new im0(z25Var, z25Var, z25Var);
        im0Var3.j = e25Var;
        im0Var3.g = be9Var;
        im0Var3.f = be9Var2;
        this.e = im0Var3;
        im0Var3.k = true;
    }

    public final void a() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((gm0) it.next()).updateColors();
        }
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void b(float f) {
        s15 s15Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.k != f) {
            this.k = f;
            if (Build.VERSION.SDK_INT >= 31 && (s15Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = m;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = ol.S1(fArr[i], n[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (s15Var.k != colorMatrixColorFilter) {
                    s15Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < s15Var.b; i2++) {
                        ((q15) s15Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            a();
        }
    }
}
