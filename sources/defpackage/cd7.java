package defpackage;
public final class cd7 implements c3a {
    public final zy4 a;
    public final zjc b;
    public final ua4 c;

    public cd7(zjc zjcVar, ua4 ua4Var, zy4 zy4Var) {
        this.b = zjcVar;
        ua4Var.getClass();
        this.c = ua4Var;
        this.a = zy4Var;
    }

    @Override
    public final zy4 a() {
        zy4 zy4Var = this.a;
        if (ct8.B(zy4Var)) {
            return zy4Var.i();
        }
        return ((xy4) zy4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        f3a.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        yjc yjcVar = ((zy4) obj).unknownFields;
        if (yjcVar.e) {
            yjcVar.e = false;
        }
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override
    public final boolean e(zy4 zy4Var, zy4 zy4Var2) {
        this.b.getClass();
        if (!zy4Var.unknownFields.equals(zy4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(zy4 zy4Var) {
        this.b.getClass();
        return zy4Var.unknownFields.hashCode();
    }

    @Override
    public final int g(zy4 zy4Var) {
        this.b.getClass();
        yjc yjcVar = zy4Var.unknownFields;
        int i = yjcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < yjcVar.a; i3++) {
            int h = jn2.h(yjcVar.b[i3] >>> 3) + jn2.g(2);
            int g = jn2.g(3);
            int size = ((z61) yjcVar.c[i3]).size();
            i2 += jn2.h(size) + size + g + h + (jn2.g(1) << 1);
        }
        yjcVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, lg0 lg0Var, ta4 ta4Var) {
        this.b.getClass();
        zjc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void i(Object obj, xi9 xi9Var) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
