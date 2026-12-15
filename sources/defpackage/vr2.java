package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class vr2 extends n3 {
    public final Object b;
    public int c;
    public final wr2 d;

    public vr2(wr2 wr2Var, int i) {
        super((byte) 0, false);
        this.d = wr2Var;
        Object obj = wr2.w;
        this.b = wr2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        wr2 wr2Var = this.d;
        if (i != -1 && i < wr2Var.size() && k6f.a(obj, wr2Var.g(this.c))) {
            return;
        }
        Object obj2 = wr2.w;
        this.c = wr2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        wr2 wr2Var = this.d;
        Map d = wr2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return wr2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        wr2 wr2Var = this.d;
        Map d = wr2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            wr2Var.put(obj2, obj);
            return null;
        }
        Object l = wr2Var.l(i);
        int i2 = this.c;
        Object[] objArr = wr2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
