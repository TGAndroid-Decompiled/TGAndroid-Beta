package defpackage;

import android.graphics.RectF;
public final class rd6 implements Comparable {
    public final Object a;
    public int b;
    public final nnc c;
    public final nnc d;
    public final onc e;
    public final nnc f;
    public boolean h = false;

    public rd6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new nnc(f);
        this.c = new nnc(i);
        this.e = new onc();
        this.f = new nnc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof onc) {
            ((onc) obj).c(z);
        }
    }

    public final RectF b() {
        onc oncVar = this.e;
        RectF rectF = oncVar.e;
        rectF.set(oncVar.a.a, oncVar.b.a, oncVar.c.a, oncVar.d.a);
        return rectF;
    }

    public final float c() {
        return q4f.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((rd6) obj).b);
    }
}
