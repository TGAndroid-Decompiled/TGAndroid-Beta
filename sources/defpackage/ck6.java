package defpackage;

import android.graphics.RectF;
public final class ck6 implements Comparable {
    public final Object a;
    public int b;
    public final nxc c;
    public final nxc d;
    public final oxc e;
    public final nxc f;
    public boolean h = false;

    public ck6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new nxc(f);
        this.c = new nxc(i);
        this.e = new oxc();
        this.f = new nxc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof oxc) {
            ((oxc) obj).c(z);
        }
    }

    public final RectF b() {
        oxc oxcVar = this.e;
        RectF rectF = oxcVar.e;
        rectF.set(oxcVar.a.a, oxcVar.b.a, oxcVar.c.a, oxcVar.d.a);
        return rectF;
    }

    public final float c() {
        return igf.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((ck6) obj).b);
    }
}
