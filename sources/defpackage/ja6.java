package defpackage;

import android.graphics.RectF;
public final class ja6 implements Comparable {
    public final Object a;
    public int b;
    public final jkf c;
    public final jkf d;
    public final kkf e;
    public final jkf f;
    public boolean h = false;

    public ja6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new jkf(f);
        this.c = new jkf(i);
        this.e = new kkf();
        this.f = new jkf(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof kkf) {
            ((kkf) obj).c(z);
        }
    }

    public final RectF b() {
        kkf kkfVar = this.e;
        RectF rectF = kkfVar.e;
        rectF.set(kkfVar.a.a, kkfVar.b.a, kkfVar.c.a, kkfVar.d.a);
        return rectF;
    }

    public final float c() {
        return o3i.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((ja6) obj).b);
    }
}
