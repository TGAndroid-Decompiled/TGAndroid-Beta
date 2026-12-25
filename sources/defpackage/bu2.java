package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class bu2 extends n3 {
    public final Object b;
    public int c;
    public final cu2 d;

    public bu2(cu2 cu2Var, int i) {
        super((byte) 0, false);
        this.d = cu2Var;
        Object obj = cu2.w;
        this.b = cu2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        cu2 cu2Var = this.d;
        if (i != -1 && i < cu2Var.size() && kif.a(obj, cu2Var.g(this.c))) {
            return;
        }
        Object obj2 = cu2.w;
        this.c = cu2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        cu2 cu2Var = this.d;
        Map d = cu2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return cu2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        cu2 cu2Var = this.d;
        Map d = cu2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            cu2Var.put(obj2, obj);
            return null;
        }
        Object l = cu2Var.l(i);
        int i2 = this.c;
        Object[] objArr = cu2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
