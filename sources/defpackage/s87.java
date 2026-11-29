package defpackage;
public final class s87 implements yw9 {
    public final bw4 a;
    public final vcc b;
    public final z84 c;

    public s87(vcc vccVar, z84 z84Var, bw4 bw4Var) {
        this.b = vccVar;
        z84Var.getClass();
        this.c = z84Var;
        this.a = bw4Var;
    }

    @Override
    public final bw4 a() {
        bw4 bw4Var = this.a;
        if (um8.A(bw4Var)) {
            return bw4Var.i();
        }
        return ((zv4) bw4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        bx9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        ucc uccVar = ((bw4) obj).unknownFields;
        if (uccVar.e) {
            uccVar.e = false;
        }
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(bw4 bw4Var, bw4 bw4Var2) {
        this.b.getClass();
        if (!bw4Var.unknownFields.equals(bw4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(bw4 bw4Var) {
        this.b.getClass();
        return bw4Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, jcd jcdVar) {
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override
    public final int h(bw4 bw4Var) {
        this.b.getClass();
        ucc uccVar = bw4Var.unknownFields;
        int i = uccVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < uccVar.a; i3++) {
            int h = em2.h(uccVar.b[i3] >>> 3) + em2.g(2);
            int g = em2.g(3);
            int size = ((n61) uccVar.c[i3]).size();
            i2 += em2.h(size) + size + g + h + (em2.g(1) << 1);
        }
        uccVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, cg0 cg0Var, y84 y84Var) {
        this.b.getClass();
        vcc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
