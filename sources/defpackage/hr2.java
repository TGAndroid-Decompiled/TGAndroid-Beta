package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class hr2 extends n3 {
    public final Object b;
    public int c;
    public final ir2 d;

    public hr2(ir2 ir2Var, int i) {
        super((byte) 0, false);
        this.d = ir2Var;
        Object obj = ir2.x;
        this.b = ir2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        ir2 ir2Var = this.d;
        if (i != -1 && i < ir2Var.size() && jxh.a(obj, ir2Var.g(this.c))) {
            return;
        }
        Object obj2 = ir2.x;
        this.c = ir2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        ir2 ir2Var = this.d;
        Map d = ir2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return ir2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        ir2 ir2Var = this.d;
        Map d = ir2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            ir2Var.put(obj2, obj);
            return null;
        }
        Object l = ir2Var.l(i);
        int i2 = this.c;
        Object[] objArr = ir2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
