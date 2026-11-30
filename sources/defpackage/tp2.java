package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class tp2 extends n3 {
    public final Object b;
    public int c;
    public final up2 d;

    public tp2(up2 up2Var, int i) {
        super((byte) 0, false);
        this.d = up2Var;
        Object obj = up2.w;
        this.b = up2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        up2 up2Var = this.d;
        if (i != -1 && i < up2Var.size() && sxe.a(obj, up2Var.g(this.c))) {
            return;
        }
        Object obj2 = up2.w;
        this.c = up2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        up2 up2Var = this.d;
        Map d = up2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return up2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        up2 up2Var = this.d;
        Map d = up2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            up2Var.put(obj2, obj);
            return null;
        }
        Object l = up2Var.l(i);
        int i2 = this.c;
        Object[] objArr = up2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
