package defpackage;

import java.util.Map;
public final class ndg extends n3 {
    public final Object b;
    public int c;
    public final ir2 d;

    public ndg(ir2 ir2Var, int i) {
        super((byte) 2, false);
        this.d = ir2Var;
        Object[] objArr = ir2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        ir2 ir2Var = this.d;
        if (i != -1 && i < ir2Var.size()) {
            int i2 = this.c;
            Object[] objArr = ir2Var.d;
            objArr.getClass();
            if (x8i.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = ir2.x;
        this.c = ir2Var.s(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        ir2 ir2Var = this.d;
        Map m = ir2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = ir2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        ir2 ir2Var = this.d;
        Map m = ir2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            ir2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = ir2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
