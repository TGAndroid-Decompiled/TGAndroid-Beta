package defpackage;
public final class aa7 implements vy9 {
    public final xw4 a;
    public final tec b;
    public final c94 c;

    public aa7(tec tecVar, c94 c94Var, xw4 xw4Var) {
        this.b = tecVar;
        c94Var.getClass();
        this.c = c94Var;
        this.a = xw4Var;
    }

    @Override
    public final xw4 a() {
        xw4 xw4Var = this.a;
        if (vo8.A(xw4Var)) {
            return xw4Var.i();
        }
        return ((vw4) xw4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        yy9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        sec secVar = ((xw4) obj).unknownFields;
        if (secVar.e) {
            secVar.e = false;
        }
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final boolean e(xw4 xw4Var, xw4 xw4Var2) {
        this.b.getClass();
        if (!xw4Var.unknownFields.equals(xw4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(xw4 xw4Var) {
        this.b.getClass();
        return xw4Var.unknownFields.hashCode();
    }

    @Override
    public final int g(xw4 xw4Var) {
        this.b.getClass();
        sec secVar = xw4Var.unknownFields;
        int i = secVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < secVar.a; i3++) {
            int h = am2.h(secVar.b[i3] >>> 3) + am2.g(2);
            int g = am2.g(3);
            int size = ((z51) secVar.c[i3]).size();
            i2 += am2.h(size) + size + g + h + (am2.g(1) << 1);
        }
        secVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, mf0 mf0Var, b94 b94Var) {
        this.b.getClass();
        tec.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void i(Object obj, l25 l25Var) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }
}
