package defpackage;

import android.graphics.RectF;
public final class b86 implements Comparable {
    public final Object a;
    public int b;
    public final rfc c;
    public final rfc d;
    public final sfc e;
    public final rfc f;
    public boolean h = false;

    public b86(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new rfc(f);
        this.c = new rfc(i);
        this.e = new sfc();
        this.f = new rfc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof sfc) {
            ((sfc) obj).c(z);
        }
    }

    public final RectF b() {
        sfc sfcVar = this.e;
        RectF rectF = sfcVar.e;
        rectF.set(sfcVar.a.a, sfcVar.b.a, sfcVar.c.a, sfcVar.d.a);
        return rectF;
    }

    public final float c() {
        return bwe.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((b86) obj).b);
    }
}
