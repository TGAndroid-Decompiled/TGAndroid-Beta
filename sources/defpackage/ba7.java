package defpackage;
public final class ba7 implements yy9 {
    public final yw4 a;
    public final wec b;
    public final d94 c;

    public ba7(wec wecVar, d94 d94Var, yw4 yw4Var) {
        this.b = wecVar;
        d94Var.getClass();
        this.c = d94Var;
        this.a = yw4Var;
    }

    @Override
    public final yw4 a() {
        yw4 yw4Var = this.a;
        if (yo8.A(yw4Var)) {
            return yw4Var.i();
        }
        return ((ww4) yw4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        bz9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        vec vecVar = ((yw4) obj).unknownFields;
        if (vecVar.e) {
            vecVar.e = false;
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
    public final boolean e(yw4 yw4Var, yw4 yw4Var2) {
        this.b.getClass();
        if (!yw4Var.unknownFields.equals(yw4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(yw4 yw4Var) {
        this.b.getClass();
        return yw4Var.unknownFields.hashCode();
    }

    @Override
    public final int g(yw4 yw4Var) {
        this.b.getClass();
        vec vecVar = yw4Var.unknownFields;
        int i = vecVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < vecVar.a; i3++) {
            int h = am2.h(vecVar.b[i3] >>> 3) + am2.g(2);
            int g = am2.g(3);
            int size = ((z51) vecVar.c[i3]).size();
            i2 += am2.h(size) + size + g + h + (am2.g(1) << 1);
        }
        vecVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, mf0 mf0Var, c94 c94Var) {
        this.b.getClass();
        wec.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void i(Object obj, m25 m25Var) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }
}
