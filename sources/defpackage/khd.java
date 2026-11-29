package defpackage;

import java.util.Map;
public final class khd extends n3 {
    public final Object b;
    public int c;
    public final rq2 d;

    public khd(rq2 rq2Var, int i) {
        super((byte) 1, false);
        this.d = rq2Var;
        Object[] objArr = rq2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        rq2 rq2Var = this.d;
        if (i != -1 && i < rq2Var.size()) {
            int i2 = this.c;
            Object[] objArr = rq2Var.d;
            objArr.getClass();
            if (ccf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = rq2.w;
        this.c = rq2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        rq2 rq2Var = this.d;
        Map n = rq2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = rq2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        rq2 rq2Var = this.d;
        Map n = rq2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            rq2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = rq2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = rq2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
