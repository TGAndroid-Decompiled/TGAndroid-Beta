package defpackage;

import java.util.Map;
public final class tkd extends n3 {
    public final Object b;
    public int c;
    public final cr2 d;

    public tkd(cr2 cr2Var, int i) {
        super((byte) 1, false);
        this.d = cr2Var;
        Object[] objArr = cr2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        cr2 cr2Var = this.d;
        if (i != -1 && i < cr2Var.size()) {
            int i2 = this.c;
            Object[] objArr = cr2Var.d;
            objArr.getClass();
            if (off.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = cr2.w;
        this.c = cr2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        cr2 cr2Var = this.d;
        Map n = cr2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = cr2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        cr2 cr2Var = this.d;
        Map n = cr2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            cr2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = cr2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = cr2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
