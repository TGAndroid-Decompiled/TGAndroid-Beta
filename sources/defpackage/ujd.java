package defpackage;

import java.util.Map;
public final class ujd extends n3 {
    public final Object b;
    public int c;
    public final oq2 d;

    public ujd(oq2 oq2Var, int i) {
        super((byte) 1, false);
        this.d = oq2Var;
        Object[] objArr = oq2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        oq2 oq2Var = this.d;
        if (i != -1 && i < oq2Var.size()) {
            int i2 = this.c;
            Object[] objArr = oq2Var.d;
            objArr.getClass();
            if (pef.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = oq2.w;
        this.c = oq2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        oq2 oq2Var = this.d;
        Map n = oq2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = oq2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        oq2 oq2Var = this.d;
        Map n = oq2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            oq2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = oq2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = oq2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
