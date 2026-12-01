package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class nq2 extends n3 {
    public final Object b;
    public int c;
    public final oq2 d;

    public nq2(oq2 oq2Var, int i) {
        super((byte) 0, false);
        this.d = oq2Var;
        Object obj = oq2.w;
        this.b = oq2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        oq2 oq2Var = this.d;
        if (i != -1 && i < oq2Var.size() && p0f.a(obj, oq2Var.g(this.c))) {
            return;
        }
        Object obj2 = oq2.w;
        this.c = oq2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        oq2 oq2Var = this.d;
        Map d = oq2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return oq2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        oq2 oq2Var = this.d;
        Map d = oq2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            oq2Var.put(obj2, obj);
            return null;
        }
        Object l = oq2Var.l(i);
        int i2 = this.c;
        Object[] objArr = oq2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
