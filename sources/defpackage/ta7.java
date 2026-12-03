package defpackage;
public final class ta7 implements oz9 {
    public final rx4 a;
    public final sfc b;
    public final x94 c;

    public ta7(sfc sfcVar, x94 x94Var, rx4 rx4Var) {
        this.b = sfcVar;
        x94Var.getClass();
        this.c = x94Var;
        this.a = rx4Var;
    }

    @Override
    public final rx4 a() {
        rx4 rx4Var = this.a;
        if (np8.A(rx4Var)) {
            return rx4Var.i();
        }
        return ((px4) rx4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        rz9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        rfc rfcVar = ((rx4) obj).unknownFields;
        if (rfcVar.e) {
            rfcVar.e = false;
        }
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(rx4 rx4Var, rx4 rx4Var2) {
        this.b.getClass();
        if (!rx4Var.unknownFields.equals(rx4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(rx4 rx4Var) {
        this.b.getClass();
        return rx4Var.unknownFields.hashCode();
    }

    @Override
    public final int g(rx4 rx4Var) {
        this.b.getClass();
        rfc rfcVar = rx4Var.unknownFields;
        int i = rfcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rfcVar.a; i3++) {
            int h = om2.h(rfcVar.b[i3] >>> 3) + om2.g(2);
            int g = om2.g(3);
            int size = ((l61) rfcVar.c[i3]).size();
            i2 += om2.h(size) + size + g + h + (om2.g(1) << 1);
        }
        rfcVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, zf0 zf0Var, w94 w94Var) {
        this.b.getClass();
        sfc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void i(Object obj, uu2 uu2Var) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }
}
