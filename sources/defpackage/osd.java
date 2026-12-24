package defpackage;

import java.util.Map;
public final class osd extends n3 {
    public final Object b;
    public int c;
    public final ur2 d;

    public osd(ur2 ur2Var, int i) {
        super((byte) 1, false);
        this.d = ur2Var;
        Object[] objArr = ur2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        ur2 ur2Var = this.d;
        if (i != -1 && i < ur2Var.size()) {
            int i2 = this.c;
            Object[] objArr = ur2Var.d;
            objArr.getClass();
            if (nnf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = ur2.w;
        this.c = ur2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        ur2 ur2Var = this.d;
        Map n = ur2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = ur2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        ur2 ur2Var = this.d;
        Map n = ur2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            ur2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = ur2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = ur2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
