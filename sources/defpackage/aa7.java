package defpackage;
public final class aa7 implements zy9 {
    public final xw4 a;
    public final yec b;
    public final c94 c;

    public aa7(yec yecVar, c94 c94Var, xw4 xw4Var) {
        this.b = yecVar;
        c94Var.getClass();
        this.c = c94Var;
        this.a = xw4Var;
    }

    @Override
    public final xw4 a() {
        xw4 xw4Var = this.a;
        if (zo8.A(xw4Var)) {
            return xw4Var.i();
        }
        return ((vw4) xw4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        cz9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        xec xecVar = ((xw4) obj).unknownFields;
        if (xecVar.e) {
            xecVar.e = false;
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
        xec xecVar = xw4Var.unknownFields;
        int i = xecVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < xecVar.a; i3++) {
            int h = am2.h(xecVar.b[i3] >>> 3) + am2.g(2);
            int g = am2.g(3);
            int size = ((z51) xecVar.c[i3]).size();
            i2 += am2.h(size) + size + g + h + (am2.g(1) << 1);
        }
        xecVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, mf0 mf0Var, b94 b94Var) {
        this.b.getClass();
        yec.a(obj);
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
