package defpackage;

import java.util.Map;
public final class ang extends o3 {
    public final Object b;
    public int c;
    public final sp2 d;

    public ang(sp2 sp2Var, int i) {
        super((byte) 1, false);
        this.d = sp2Var;
        Object[] objArr = sp2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        sp2 sp2Var = this.d;
        if (i != -1 && i < sp2Var.size()) {
            int i2 = this.c;
            Object[] objArr = sp2Var.d;
            objArr.getClass();
            if (yli.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = sp2.x;
        this.c = sp2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        sp2 sp2Var = this.d;
        Map n = sp2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = sp2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        sp2 sp2Var = this.d;
        Map n = sp2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            sp2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = sp2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = sp2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
