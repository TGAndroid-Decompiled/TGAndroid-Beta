package defpackage;

import android.graphics.RectF;
public final class qc6 implements Comparable {
    public final Object a;
    public int b;
    public final ilc c;
    public final ilc d;
    public final jlc e;
    public final ilc f;
    public boolean h = false;

    public qc6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new ilc(f);
        this.c = new ilc(i);
        this.e = new jlc();
        this.f = new ilc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof jlc) {
            ((jlc) obj).c(z);
        }
    }

    public final RectF b() {
        jlc jlcVar = this.e;
        RectF rectF = jlcVar.e;
        rectF.set(jlcVar.a.a, jlcVar.b.a, jlcVar.c.a, jlcVar.d.a);
        return rectF;
    }

    public final float c() {
        return i2f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((qc6) obj).b);
    }
}
