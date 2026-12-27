package defpackage;

import java.util.Map;
public final class jlf extends n3 {
    public final Object b;
    public int c;
    public final wt2 d;

    public jlf(wt2 wt2Var, int i) {
        super((byte) 1, false);
        this.d = wt2Var;
        Object[] objArr = wt2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        wt2 wt2Var = this.d;
        if (i != -1 && i < wt2Var.size()) {
            int i2 = this.c;
            Object[] objArr = wt2Var.d;
            objArr.getClass();
            if (gih.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = wt2.w;
        this.c = wt2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        wt2 wt2Var = this.d;
        Map n = wt2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = wt2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        wt2 wt2Var = this.d;
        Map n = wt2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            wt2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = wt2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = wt2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
