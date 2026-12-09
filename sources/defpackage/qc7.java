package defpackage;
public final class qc7 implements c2a {
    public final ly4 a;
    public final jic b;
    public final fa4 c;

    public qc7(jic jicVar, fa4 fa4Var, ly4 ly4Var) {
        this.b = jicVar;
        fa4Var.getClass();
        this.c = fa4Var;
        this.a = ly4Var;
    }

    @Override
    public final ly4 a() {
        ly4 ly4Var = this.a;
        if (js8.A(ly4Var)) {
            return ly4Var.i();
        }
        return ((jy4) ly4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        f2a.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        iic iicVar = ((ly4) obj).unknownFields;
        if (iicVar.e) {
            iicVar.e = false;
        }
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override
    public final boolean e(ly4 ly4Var, ly4 ly4Var2) {
        this.b.getClass();
        if (!ly4Var.unknownFields.equals(ly4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(ly4 ly4Var) {
        this.b.getClass();
        return ly4Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, xu9 xu9Var) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override
    public final int h(ly4 ly4Var) {
        this.b.getClass();
        iic iicVar = ly4Var.unknownFields;
        int i = iicVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < iicVar.a; i3++) {
            int h = xm2.h(iicVar.b[i3] >>> 3) + xm2.g(2);
            int g = xm2.g(3);
            int size = ((w61) iicVar.c[i3]).size();
            i2 += xm2.h(size) + size + g + h + (xm2.g(1) << 1);
        }
        iicVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, kg0 kg0Var, ea4 ea4Var) {
        this.b.getClass();
        jic.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
