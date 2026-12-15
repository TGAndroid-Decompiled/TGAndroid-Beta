package defpackage;
public final class fd7 implements f3a {
    public final cz4 a;
    public final dkc b;
    public final va4 c;

    public fd7(dkc dkcVar, va4 va4Var, cz4 cz4Var) {
        this.b = dkcVar;
        va4Var.getClass();
        this.c = va4Var;
        this.a = cz4Var;
    }

    @Override
    public final cz4 a() {
        cz4 cz4Var = this.a;
        if (ft8.B(cz4Var)) {
            return cz4Var.i();
        }
        return ((az4) cz4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        i3a.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        ckc ckcVar = ((cz4) obj).unknownFields;
        if (ckcVar.e) {
            ckcVar.e = false;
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
    public final boolean e(cz4 cz4Var, cz4 cz4Var2) {
        this.b.getClass();
        if (!cz4Var.unknownFields.equals(cz4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(cz4 cz4Var) {
        this.b.getClass();
        return cz4Var.unknownFields.hashCode();
    }

    @Override
    public final int g(cz4 cz4Var) {
        this.b.getClass();
        ckc ckcVar = cz4Var.unknownFields;
        int i = ckcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ckcVar.a; i3++) {
            int h = jn2.h(ckcVar.b[i3] >>> 3) + jn2.g(2);
            int g = jn2.g(3);
            int size = ((z61) ckcVar.c[i3]).size();
            i2 += jn2.h(size) + size + g + h + (jn2.g(1) << 1);
        }
        ckcVar.d = i2;
        return i2;
    }

    @Override
    public final void h(Object obj, lg0 lg0Var, ua4 ua4Var) {
        this.b.getClass();
        dkc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void i(Object obj, aj9 aj9Var) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
