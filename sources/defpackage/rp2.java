package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class rp2 extends o3 {
    public final Object b;
    public int c;
    public final sp2 d;

    public rp2(sp2 sp2Var, int i) {
        super((byte) 0);
        this.d = sp2Var;
        Object obj = sp2.x;
        this.b = sp2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        sp2 sp2Var = this.d;
        if (i != -1 && i < sp2Var.size() && Objects.equals(obj, sp2Var.g(this.c))) {
            return;
        }
        Object obj2 = sp2.x;
        this.c = sp2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        sp2 sp2Var = this.d;
        Map d = sp2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return sp2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        sp2 sp2Var = this.d;
        Map d = sp2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            sp2Var.put(obj2, obj);
            return null;
        }
        Object l = sp2Var.l(i);
        int i2 = this.c;
        Object[] objArr = sp2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
