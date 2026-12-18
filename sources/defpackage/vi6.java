package defpackage;

import android.graphics.RectF;
public final class vi6 implements Comparable {
    public final Object a;
    public int b;
    public final jwc c;
    public final jwc d;
    public final kwc e;
    public final jwc f;
    public boolean h = false;

    public vi6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new jwc(f);
        this.c = new jwc(i);
        this.e = new kwc();
        this.f = new jwc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof kwc) {
            ((kwc) obj).c(z);
        }
    }

    public final RectF b() {
        kwc kwcVar = this.e;
        RectF rectF = kwcVar.e;
        rectF.set(kwcVar.a.a, kwcVar.b.a, kwcVar.c.a, kwcVar.d.a);
        return rectF;
    }

    public final float c() {
        return dff.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((vi6) obj).b);
    }
}
