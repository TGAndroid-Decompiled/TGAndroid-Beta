package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class qq2 extends n3 {
    public final Object b;
    public int c;
    public final rq2 d;

    public qq2(rq2 rq2Var, int i) {
        super((byte) 0, false);
        this.d = rq2Var;
        Object obj = rq2.w;
        this.b = rq2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        rq2 rq2Var = this.d;
        if (i != -1 && i < rq2Var.size() && eye.a(obj, rq2Var.g(this.c))) {
            return;
        }
        Object obj2 = rq2.w;
        this.c = rq2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        rq2 rq2Var = this.d;
        Map d = rq2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return rq2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        rq2 rq2Var = this.d;
        Map d = rq2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            rq2Var.put(obj2, obj);
            return null;
        }
        Object l = rq2Var.l(i);
        int i2 = this.c;
        Object[] objArr = rq2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
