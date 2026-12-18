package defpackage;

import java.util.Map;
public final class rxd extends n3 {
    public final Object b;
    public int c;
    public final bt2 d;

    public rxd(bt2 bt2Var, int i) {
        super((byte) 2, false);
        this.d = bt2Var;
        Object[] objArr = bt2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        bt2 bt2Var = this.d;
        if (i != -1 && i < bt2Var.size()) {
            int i2 = this.c;
            Object[] objArr = bt2Var.d;
            objArr.getClass();
            if (esf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = bt2.w;
        this.c = bt2Var.s(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        bt2 bt2Var = this.d;
        Map m = bt2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = bt2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override
    public final Object setValue(Object obj) {
        bt2 bt2Var = this.d;
        Map m = bt2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            bt2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = bt2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
