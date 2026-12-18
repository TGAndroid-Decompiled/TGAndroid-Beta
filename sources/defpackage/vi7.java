package defpackage;
public final class vi7 implements vaa {
    public final d35 a;
    public final tsc b;
    public final fe4 c;

    public vi7(tsc tscVar, fe4 fe4Var, d35 d35Var) {
        this.b = tscVar;
        fe4Var.getClass();
        this.c = fe4Var;
        this.a = d35Var;
    }

    @Override
    public final d35 a() {
        d35 d35Var = this.a;
        if (wz8.B(d35Var)) {
            return d35Var.i();
        }
        return ((b35) d35Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        yaa.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        ssc sscVar = ((d35) obj).unknownFields;
        if (sscVar.e) {
            sscVar.e = false;
        }
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(d35 d35Var, d35 d35Var2) {
        this.b.getClass();
        if (!d35Var.unknownFields.equals(d35Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(d35 d35Var) {
        this.b.getClass();
        return d35Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, sud sudVar) {
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override
    public final int h(d35 d35Var) {
        this.b.getClass();
        ssc sscVar = d35Var.unknownFields;
        int i = sscVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < sscVar.a; i3++) {
            int h = mo2.h(sscVar.b[i3] >>> 3) + mo2.g(2);
            int g = mo2.g(3);
            int size = ((q71) sscVar.c[i3]).size();
            i2 += mo2.h(size) + size + g + h + (mo2.g(1) << 1);
        }
        sscVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, wg0 wg0Var, ee4 ee4Var) {
        this.b.getClass();
        tsc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
