package defpackage;

import android.graphics.RectF;
public final class td6 implements Comparable {
    public final Object a;
    public int b;
    public final o8f c;
    public final o8f d;
    public final p8f e;
    public final o8f f;
    public boolean h = false;

    public td6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new o8f(f);
        this.c = new o8f(i);
        this.e = new p8f();
        this.f = new o8f(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof p8f) {
            ((p8f) obj).c(z);
        }
    }

    public final RectF b() {
        p8f p8fVar = this.e;
        RectF rectF = p8fVar.e;
        rectF.set(p8fVar.a.a, p8fVar.b.a, p8fVar.c.a, p8fVar.d.a);
        return rectF;
    }

    public final float c() {
        return trh.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((td6) obj).b);
    }
}
