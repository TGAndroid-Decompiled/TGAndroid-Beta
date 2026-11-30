package defpackage;

import java.util.Map;
public final class qid extends n3 {
    public final Object b;
    public int c;
    public final vp2 d;

    public qid(vp2 vp2Var, int i) {
        super((byte) 1, false);
        this.d = vp2Var;
        Object[] objArr = vp2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        vp2 vp2Var = this.d;
        if (i != -1 && i < vp2Var.size()) {
            int i2 = this.c;
            Object[] objArr = vp2Var.d;
            objArr.getClass();
            if (kdf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = vp2.w;
        this.c = vp2Var.x(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        vp2 vp2Var = this.d;
        Map n = vp2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = vp2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        vp2 vp2Var = this.d;
        Map n = vp2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            vp2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = vp2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = vp2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
