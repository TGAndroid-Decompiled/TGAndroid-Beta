package defpackage;

import android.graphics.RectF;
public final class e96 implements Comparable {
    public final Object a;
    public int b;
    public final ygc c;
    public final ygc d;
    public final zgc e;
    public final ygc f;
    public boolean h = false;

    public e96(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new ygc(f);
        this.c = new ygc(i);
        this.e = new zgc();
        this.f = new ygc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof zgc) {
            ((zgc) obj).c(z);
        }
    }

    public final RectF b() {
        zgc zgcVar = this.e;
        RectF rectF = zgcVar.e;
        rectF.set(zgcVar.a.a, zgcVar.b.a, zgcVar.c.a, zgcVar.d.a);
        return rectF;
    }

    public final float c() {
        return xxe.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((e96) obj).b);
    }
}
