package defpackage;

import android.graphics.RectF;
public final class va6 implements Comparable {
    public final Object a;
    public int b;
    public final ajc c;
    public final ajc d;
    public final bjc e;
    public final ajc f;
    public boolean h = false;

    public va6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new ajc(f);
        this.c = new ajc(i);
        this.e = new bjc();
        this.f = new ajc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof bjc) {
            ((bjc) obj).c(z);
        }
    }

    public final RectF b() {
        bjc bjcVar = this.e;
        RectF rectF = bjcVar.e;
        rectF.set(bjcVar.a.a, bjcVar.b.a, bjcVar.c.a, bjcVar.d.a);
        return rectF;
    }

    public final float c() {
        return yze.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((va6) obj).b);
    }
}
