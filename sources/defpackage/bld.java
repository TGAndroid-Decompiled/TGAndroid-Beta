package defpackage;

import java.util.Map;
public final class bld extends n3 {
    public final Object b;
    public int c;
    public final kr2 d;

    public bld(kr2 kr2Var, int i) {
        super((byte) 2, false);
        this.d = kr2Var;
        Object[] objArr = kr2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        kr2 kr2Var = this.d;
        if (i != -1 && i < kr2Var.size()) {
            int i2 = this.c;
            Object[] objArr = kr2Var.d;
            objArr.getClass();
            if (iff.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = kr2.w;
        this.c = kr2Var.s(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        kr2 kr2Var = this.d;
        Map m = kr2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = kr2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        kr2 kr2Var = this.d;
        Map m = kr2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            kr2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = kr2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
