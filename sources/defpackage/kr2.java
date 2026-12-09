package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class kr2 extends n3 {
    public final Object b;
    public int c;
    public final lr2 d;

    public kr2(lr2 lr2Var, int i) {
        super((byte) 0, false);
        this.d = lr2Var;
        Object obj = lr2.w;
        this.b = lr2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        lr2 lr2Var = this.d;
        if (i != -1 && i < lr2Var.size() && i4f.a(obj, lr2Var.g(this.c))) {
            return;
        }
        Object obj2 = lr2.w;
        this.c = lr2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        lr2 lr2Var = this.d;
        Map d = lr2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return lr2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        lr2 lr2Var = this.d;
        Map d = lr2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            lr2Var.put(obj2, obj);
            return null;
        }
        Object l = lr2Var.l(i);
        int i2 = this.c;
        Object[] objArr = lr2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
