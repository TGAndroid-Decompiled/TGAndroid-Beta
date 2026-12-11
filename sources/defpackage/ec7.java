package defpackage;
public final class ec7 implements t1a {
    public final jy4 a;
    public final zhc b;
    public final ea4 c;

    public ec7(zhc zhcVar, ea4 ea4Var, jy4 jy4Var) {
        this.b = zhcVar;
        ea4Var.getClass();
        this.c = ea4Var;
        this.a = jy4Var;
    }

    @Override
    public final jy4 a() {
        jy4 jy4Var = this.a;
        if (zr8.A(jy4Var)) {
            return jy4Var.i();
        }
        return ((hy4) jy4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        w1a.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        yhc yhcVar = ((jy4) obj).unknownFields;
        if (yhcVar.e) {
            yhcVar.e = false;
        }
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }

    @Override
    public final boolean e(jy4 jy4Var, jy4 jy4Var2) {
        this.b.getClass();
        if (!jy4Var.unknownFields.equals(jy4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(jy4 jy4Var) {
        this.b.getClass();
        return jy4Var.unknownFields.hashCode();
    }

    @Override
    public final int g(jy4 jy4Var) {
        this.b.getClass();
        yhc yhcVar = jy4Var.unknownFields;
        int i = yhcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < yhcVar.a; i3++) {
            int h = xm2.h(yhcVar.b[i3] >>> 3) + xm2.g(2);
            int g = xm2.g(3);
            int size = ((w61) yhcVar.c[i3]).size();
            i2 += xm2.h(size) + size + g + h + (xm2.g(1) << 1);
        }
        yhcVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, kg0 kg0Var, da4 da4Var) {
        this.b.getClass();
        zhc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void i(Object obj, a55 a55Var) {
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }
}
