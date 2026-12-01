package defpackage;

import android.graphics.RectF;
public final class ca6 implements Comparable {
    public final Object a;
    public int b;
    public final dic c;
    public final dic d;
    public final eic e;
    public final dic f;
    public boolean h = false;

    public ca6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new dic(f);
        this.c = new dic(i);
        this.e = new eic();
        this.f = new dic(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof eic) {
            ((eic) obj).c(z);
        }
    }

    public final RectF b() {
        eic eicVar = this.e;
        RectF rectF = eicVar.e;
        rectF.set(eicVar.a.a, eicVar.b.a, eicVar.c.a, eicVar.d.a);
        return rectF;
    }

    public final float c() {
        return aze.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((ca6) obj).b);
    }
}
