package defpackage;

import android.graphics.RectF;
public final class mb6 implements Comparable {
    public final Object a;
    public int b;
    public final xkc c;
    public final xkc d;
    public final ykc e;
    public final xkc f;
    public boolean h = false;

    public mb6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new xkc(f);
        this.c = new xkc(i);
        this.e = new ykc();
        this.f = new xkc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof ykc) {
            ((ykc) obj).c(z);
        }
    }

    public final RectF b() {
        ykc ykcVar = this.e;
        RectF rectF = ykcVar.e;
        rectF.set(ykcVar.a.a, ykcVar.b.a, ykcVar.c.a, ykcVar.d.a);
        return rectF;
    }

    public final float c() {
        return t1f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((mb6) obj).b);
    }
}
