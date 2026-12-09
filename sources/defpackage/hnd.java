package defpackage;

import java.util.Map;
public final class hnd extends n3 {
    public final Object b;
    public int c;
    public final lr2 d;

    public hnd(lr2 lr2Var, int i) {
        super((byte) 1, false);
        this.d = lr2Var;
        Object[] objArr = lr2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        lr2 lr2Var = this.d;
        if (i != -1 && i < lr2Var.size()) {
            int i2 = this.c;
            Object[] objArr = lr2Var.d;
            objArr.getClass();
            if (iif.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = lr2.w;
        this.c = lr2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        lr2 lr2Var = this.d;
        Map n = lr2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = lr2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        lr2 lr2Var = this.d;
        Map n = lr2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            lr2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = lr2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = lr2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
