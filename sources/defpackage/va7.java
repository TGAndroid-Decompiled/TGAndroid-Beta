package defpackage;
public final class va7 implements pz9 {
    public final tx4 a;
    public final tfc b;
    public final y94 c;

    public va7(tfc tfcVar, y94 y94Var, tx4 tx4Var) {
        this.b = tfcVar;
        y94Var.getClass();
        this.c = y94Var;
        this.a = tx4Var;
    }

    @Override
    public final tx4 a() {
        tx4 tx4Var = this.a;
        if (op8.A(tx4Var)) {
            return tx4Var.i();
        }
        return ((rx4) tx4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        sz9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        sfc sfcVar = ((tx4) obj).unknownFields;
        if (sfcVar.e) {
            sfcVar.e = false;
        }
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(tx4 tx4Var, tx4 tx4Var2) {
        this.b.getClass();
        if (!tx4Var.unknownFields.equals(tx4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(tx4 tx4Var) {
        this.b.getClass();
        return tx4Var.unknownFields.hashCode();
    }

    @Override
    public final int g(tx4 tx4Var) {
        this.b.getClass();
        sfc sfcVar = tx4Var.unknownFields;
        int i = sfcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < sfcVar.a; i3++) {
            int h = pm2.h(sfcVar.b[i3] >>> 3) + pm2.g(2);
            int g = pm2.g(3);
            int size = ((m61) sfcVar.c[i3]).size();
            i2 += pm2.h(size) + size + g + h + (pm2.g(1) << 1);
        }
        sfcVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, ag0 ag0Var, x94 x94Var) {
        this.b.getClass();
        tfc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void i(Object obj, vu2 vu2Var) {
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }
}
