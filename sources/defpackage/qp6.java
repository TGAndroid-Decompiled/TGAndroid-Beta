package defpackage;

import j$.util.Objects;
public final class qp6 extends dr4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public qp6(zye zyeVar, Object obj, Object obj2) {
        super(zyeVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override
    public final wye f(int i, wye wyeVar, boolean z) {
        this.e.f(i, wyeVar, z);
        if (Objects.equals(wyeVar.b, this.g) && z) {
            wyeVar.b = h;
        }
        return wyeVar;
    }

    @Override
    public final Object l(int i) {
        Object l = this.e.l(i);
        if (Objects.equals(l, this.g)) {
            return h;
        }
        return l;
    }

    @Override
    public final yye m(int i, yye yyeVar, long j) {
        this.e.m(i, yyeVar, j);
        if (Objects.equals(yyeVar.a, this.f)) {
            yyeVar.a = yye.p;
        }
        return yyeVar;
    }
}
