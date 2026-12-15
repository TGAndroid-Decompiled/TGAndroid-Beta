package defpackage;

import android.graphics.RectF;
public final class pd6 implements Comparable {
    public final Object a;
    public int b;
    public final knc c;
    public final knc d;
    public final lnc e;
    public final knc f;
    public boolean h = false;

    public pd6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new knc(f);
        this.c = new knc(i);
        this.e = new lnc();
        this.f = new knc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof lnc) {
            ((lnc) obj).c(z);
        }
    }

    public final RectF b() {
        lnc lncVar = this.e;
        RectF rectF = lncVar.e;
        rectF.set(lncVar.a.a, lncVar.b.a, lncVar.c.a, lncVar.d.a);
        return rectF;
    }

    public final float c() {
        return o4f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((pd6) obj).b);
    }
}
