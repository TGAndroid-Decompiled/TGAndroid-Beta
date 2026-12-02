package defpackage;
public final class ua7 implements pz9 {
    public final sx4 a;
    public final tfc b;
    public final x94 c;

    public ua7(tfc tfcVar, x94 x94Var, sx4 sx4Var) {
        this.b = tfcVar;
        x94Var.getClass();
        this.c = x94Var;
        this.a = sx4Var;
    }

    @Override
    public final sx4 a() {
        sx4 sx4Var = this.a;
        if (op8.A(sx4Var)) {
            return sx4Var.i();
        }
        return ((qx4) sx4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        sz9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        sfc sfcVar = ((sx4) obj).unknownFields;
        if (sfcVar.e) {
            sfcVar.e = false;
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
    public final boolean e(sx4 sx4Var, sx4 sx4Var2) {
        this.b.getClass();
        if (!sx4Var.unknownFields.equals(sx4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(sx4 sx4Var) {
        this.b.getClass();
        return sx4Var.unknownFields.hashCode();
    }

    @Override
    public final int g(sx4 sx4Var) {
        this.b.getClass();
        sfc sfcVar = sx4Var.unknownFields;
        int i = sfcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < sfcVar.a; i3++) {
            int h = om2.h(sfcVar.b[i3] >>> 3) + om2.g(2);
            int g = om2.g(3);
            int size = ((l61) sfcVar.c[i3]).size();
            i2 += om2.h(size) + size + g + h + (om2.g(1) << 1);
        }
        sfcVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, zf0 zf0Var, w94 w94Var) {
        this.b.getClass();
        tfc.a(obj);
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
