package defpackage;

import java.util.Map;
public final class and extends n3 {
    public final Object b;
    public int c;
    public final kr2 d;

    public and(kr2 kr2Var, int i) {
        super((byte) 1, false);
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
            if (aif.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = kr2.w;
        this.c = kr2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        kr2 kr2Var = this.d;
        Map n = kr2Var.n();
        if (n != null) {
            return n.get(this.b);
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
        Map n = kr2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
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
        int i2 = this.c;
        Object[] objArr2 = kr2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
