package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class gr2 extends n3 {
    public final Object b;
    public int c;
    public final hr2 d;

    public gr2(hr2 hr2Var, int i) {
        super((byte) 0, false);
        this.d = hr2Var;
        Object obj = hr2.x;
        this.b = hr2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        hr2 hr2Var = this.d;
        if (i != -1 && i < hr2Var.size() && qth.a(obj, hr2Var.g(this.c))) {
            return;
        }
        Object obj2 = hr2.x;
        this.c = hr2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        hr2 hr2Var = this.d;
        Map d = hr2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return hr2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        hr2 hr2Var = this.d;
        Map d = hr2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            hr2Var.put(obj2, obj);
            return null;
        }
        Object l = hr2Var.l(i);
        int i2 = this.c;
        Object[] objArr = hr2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
