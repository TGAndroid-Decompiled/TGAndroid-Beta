package defpackage;

import java.util.Map;
public final class tkd extends n3 {
    public final Object b;
    public int c;
    public final br2 d;

    public tkd(br2 br2Var, int i) {
        super((byte) 1, false);
        this.d = br2Var;
        Object[] objArr = br2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        br2 br2Var = this.d;
        if (i != -1 && i < br2Var.size()) {
            int i2 = this.c;
            Object[] objArr = br2Var.d;
            objArr.getClass();
            if (off.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = br2.w;
        this.c = br2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        br2 br2Var = this.d;
        Map n = br2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = br2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        br2 br2Var = this.d;
        Map n = br2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            br2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = br2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = br2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
