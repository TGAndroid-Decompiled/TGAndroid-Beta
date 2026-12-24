package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class du2 extends n3 {
    public final Object b;
    public int c;
    public final eu2 d;

    public du2(eu2 eu2Var, int i) {
        super((byte) 0, false);
        this.d = eu2Var;
        Object obj = eu2.w;
        this.b = eu2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        eu2 eu2Var = this.d;
        if (i != -1 && i < eu2Var.size() && pjf.a(obj, eu2Var.g(this.c))) {
            return;
        }
        Object obj2 = eu2.w;
        this.c = eu2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        eu2 eu2Var = this.d;
        Map d = eu2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return eu2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        eu2 eu2Var = this.d;
        Map d = eu2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            eu2Var.put(obj2, obj);
            return null;
        }
        Object l = eu2Var.l(i);
        int i2 = this.c;
        Object[] objArr = eu2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
