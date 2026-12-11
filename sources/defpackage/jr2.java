package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class jr2 extends n3 {
    public final Object b;
    public int c;
    public final kr2 d;

    public jr2(kr2 kr2Var, int i) {
        super((byte) 0, false);
        this.d = kr2Var;
        Object obj = kr2.w;
        this.b = kr2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        kr2 kr2Var = this.d;
        if (i != -1 && i < kr2Var.size() && z3f.a(obj, kr2Var.g(this.c))) {
            return;
        }
        Object obj2 = kr2.w;
        this.c = kr2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        kr2 kr2Var = this.d;
        Map d = kr2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return kr2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        kr2 kr2Var = this.d;
        Map d = kr2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            kr2Var.put(obj2, obj);
            return null;
        }
        Object l = kr2Var.l(i);
        int i2 = this.c;
        Object[] objArr = kr2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
