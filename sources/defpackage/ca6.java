package defpackage;

import android.graphics.RectF;
public final class ca6 implements Comparable {
    public final Object a;
    public int b;
    public final aic c;
    public final aic d;
    public final bic e;
    public final aic f;
    public boolean h = false;

    public ca6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new aic(f);
        this.c = new aic(i);
        this.e = new bic();
        this.f = new aic(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof bic) {
            ((bic) obj).c(z);
        }
    }

    public final RectF b() {
        bic bicVar = this.e;
        RectF rectF = bicVar.e;
        rectF.set(bicVar.a.a, bicVar.b.a, bicVar.c.a, bicVar.d.a);
        return rectF;
    }

    public final float c() {
        return xye.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((ca6) obj).b);
    }
}
