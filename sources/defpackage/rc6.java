package defpackage;

import android.graphics.RectF;
public final class rc6 implements Comparable {
    public final Object a;
    public int b;
    public final rlc c;
    public final rlc d;
    public final slc e;
    public final rlc f;
    public boolean h = false;

    public rc6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new rlc(f);
        this.c = new rlc(i);
        this.e = new slc();
        this.f = new rlc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof slc) {
            ((slc) obj).c(z);
        }
    }

    public final RectF b() {
        slc slcVar = this.e;
        RectF rectF = slcVar.e;
        rectF.set(slcVar.a.a, slcVar.b.a, slcVar.c.a, slcVar.d.a);
        return rectF;
    }

    public final float c() {
        return r2f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((rc6) obj).b);
    }
}
