package defpackage;

import android.graphics.RectF;
public final class hb6 implements Comparable {
    public final Object a;
    public int b;
    public final qkc c;
    public final qkc d;
    public final rkc e;
    public final qkc f;
    public boolean h = false;

    public hb6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new qkc(f);
        this.c = new qkc(i);
        this.e = new rkc();
        this.f = new qkc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof rkc) {
            ((rkc) obj).c(z);
        }
    }

    public final RectF b() {
        rkc rkcVar = this.e;
        RectF rectF = rkcVar.e;
        rectF.set(rkcVar.a.a, rkcVar.b.a, rkcVar.c.a, rkcVar.d.a);
        return rectF;
    }

    public final float c() {
        return p1f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((hb6) obj).b);
    }
}
