package defpackage;

import java.util.Map;
public final class rbg extends n3 {
    public final Object b;
    public int c;
    public final hr2 d;

    public rbg(hr2 hr2Var, int i) {
        super((byte) 1, false);
        this.d = hr2Var;
        Object[] objArr = hr2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        hr2 hr2Var = this.d;
        if (i != -1 && i < hr2Var.size()) {
            int i2 = this.c;
            Object[] objArr = hr2Var.d;
            objArr.getClass();
            if (b9i.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = hr2.x;
        this.c = hr2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        hr2 hr2Var = this.d;
        Map n = hr2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = hr2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        hr2 hr2Var = this.d;
        Map n = hr2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            hr2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = hr2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = hr2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
