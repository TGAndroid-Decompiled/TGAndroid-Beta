package defpackage;
public final class lb7 implements h1a {
    public final hy4 a;
    public final phc b;
    public final ba4 c;

    public lb7(phc phcVar, ba4 ba4Var, hy4 hy4Var) {
        this.b = phcVar;
        ba4Var.getClass();
        this.c = ba4Var;
        this.a = hy4Var;
    }

    @Override
    public final hy4 a() {
        hy4 hy4Var = this.a;
        if (er8.A(hy4Var)) {
            return hy4Var.i();
        }
        return ((fy4) hy4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        k1a.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        ohc ohcVar = ((hy4) obj).unknownFields;
        if (ohcVar.e) {
            ohcVar.e = false;
        }
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override
    public final boolean e(hy4 hy4Var, hy4 hy4Var2) {
        this.b.getClass();
        if (!hy4Var.unknownFields.equals(hy4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(hy4 hy4Var) {
        this.b.getClass();
        return hy4Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, bu9 bu9Var) {
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override
    public final int h(hy4 hy4Var) {
        this.b.getClass();
        ohc ohcVar = hy4Var.unknownFields;
        int i = ohcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ohcVar.a; i3++) {
            int h = sm2.h(ohcVar.b[i3] >>> 3) + sm2.g(2);
            int g = sm2.g(3);
            int size = ((r61) ohcVar.c[i3]).size();
            i2 += sm2.h(size) + size + g + h + (sm2.g(1) << 1);
        }
        ohcVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, fg0 fg0Var, aa4 aa4Var) {
        this.b.getClass();
        phc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
