package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class br2 extends n3 {
    public final Object b;
    public int c;
    public final cr2 d;

    public br2(cr2 cr2Var, int i) {
        super((byte) 0, false);
        this.d = cr2Var;
        Object obj = cr2.w;
        this.b = cr2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        cr2 cr2Var = this.d;
        if (i != -1 && i < cr2Var.size() && n1f.a(obj, cr2Var.g(this.c))) {
            return;
        }
        Object obj2 = cr2.w;
        this.c = cr2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        cr2 cr2Var = this.d;
        Map d = cr2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return cr2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        cr2 cr2Var = this.d;
        Map d = cr2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            cr2Var.put(obj2, obj);
            return null;
        }
        Object l = cr2Var.l(i);
        int i2 = this.c;
        Object[] objArr = cr2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
