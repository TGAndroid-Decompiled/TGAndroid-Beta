package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class tr2 extends n3 {
    public final Object b;
    public int c;
    public final ur2 d;

    public tr2(ur2 ur2Var, int i) {
        super((byte) 0, false);
        this.d = ur2Var;
        Object obj = ur2.w;
        this.b = ur2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        ur2 ur2Var = this.d;
        if (i != -1 && i < ur2Var.size() && n9f.a(obj, ur2Var.g(this.c))) {
            return;
        }
        Object obj2 = ur2.w;
        this.c = ur2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        ur2 ur2Var = this.d;
        Map d = ur2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return ur2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        ur2 ur2Var = this.d;
        Map d = ur2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            ur2Var.put(obj2, obj);
            return null;
        }
        Object l = ur2Var.l(i);
        int i2 = this.c;
        Object[] objArr = ur2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
