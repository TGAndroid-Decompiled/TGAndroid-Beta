package defpackage;

import android.graphics.RectF;
public final class md6 implements Comparable {
    public final Object a;
    public int b;
    public final bnc c;
    public final bnc d;
    public final cnc e;
    public final bnc f;
    public boolean h = false;

    public md6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new bnc(f);
        this.c = new bnc(i);
        this.e = new cnc();
        this.f = new bnc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof cnc) {
            ((cnc) obj).c(z);
        }
    }

    public final RectF b() {
        cnc cncVar = this.e;
        RectF rectF = cncVar.e;
        rectF.set(cncVar.a.a, cncVar.b.a, cncVar.c.a, cncVar.d.a);
        return rectF;
    }

    public final float c() {
        return c4f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((md6) obj).b);
    }
}
