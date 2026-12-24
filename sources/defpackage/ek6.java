package defpackage;

import android.graphics.RectF;
public final class ek6 implements Comparable {
    public final Object a;
    public int b;
    public final vyc c;
    public final vyc d;
    public final wyc e;
    public final vyc f;
    public boolean h = false;

    public ek6(int i, Object obj, boolean z) {
        float f;
        this.a = obj;
        this.b = i;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d = new vyc(f);
        this.c = new vyc(i);
        this.e = new wyc();
        this.f = new vyc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof wyc) {
            ((wyc) obj).c(z);
        }
    }

    public final RectF b() {
        wyc wycVar = this.e;
        RectF rectF = wycVar.e;
        rectF.set(wycVar.a.a, wycVar.b.a, wycVar.c.a, wycVar.d.a);
        return rectF;
    }

    public final float c() {
        return qhf.a(this.d.a, 0.0f, 1.0f);
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((ek6) obj).b);
    }
}
