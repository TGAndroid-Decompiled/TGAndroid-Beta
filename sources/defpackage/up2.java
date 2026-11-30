package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class up2 extends n3 {
    public final Object b;
    public int c;
    public final vp2 d;

    public up2(vp2 vp2Var, int i) {
        super((byte) 0, false);
        this.d = vp2Var;
        Object obj = vp2.w;
        this.b = vp2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        vp2 vp2Var = this.d;
        if (i != -1 && i < vp2Var.size() && mze.a(obj, vp2Var.g(this.c))) {
            return;
        }
        Object obj2 = vp2.w;
        this.c = vp2Var.f(obj);
    }

    @Override
    public final Object getKey() {
        return this.b;
    }

    @Override
    public final Object getValue() {
        vp2 vp2Var = this.d;
        Map d = vp2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return vp2Var.l(i);
    }

    @Override
    public final Object setValue(Object obj) {
        vp2 vp2Var = this.d;
        Map d = vp2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            vp2Var.put(obj2, obj);
            return null;
        }
        Object l = vp2Var.l(i);
        int i2 = this.c;
        Object[] objArr = vp2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
