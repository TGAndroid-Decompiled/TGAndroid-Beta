package defpackage;
public final class a97 implements wx9 {
    public final bw4 a;
    public final rdc b;
    public final h84 c;

    public a97(rdc rdcVar, h84 h84Var, bw4 bw4Var) {
        this.b = rdcVar;
        h84Var.getClass();
        this.c = h84Var;
        this.a = bw4Var;
    }

    @Override
    public final bw4 a() {
        bw4 bw4Var = this.a;
        if (tn8.A(bw4Var)) {
            return bw4Var.i();
        }
        return ((zv4) bw4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        zx9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        qdc qdcVar = ((bw4) obj).unknownFields;
        if (qdcVar.e) {
            qdcVar.e = false;
        }
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        ls2.t(obj);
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
    public final void g(Object obj, pdd pddVar) {
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    @Override
    public final int h(bw4 bw4Var) {
        this.b.getClass();
        qdc qdcVar = bw4Var.unknownFields;
        int i = qdcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < qdcVar.a; i3++) {
            int h = hl2.h(qdcVar.b[i3] >>> 3) + hl2.g(2);
            int g = hl2.g(3);
            int size = ((o51) qdcVar.c[i3]).size();
            i2 += hl2.h(size) + size + g + h + (hl2.g(1) << 1);
        }
        qdcVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, cf0 cf0Var, g84 g84Var) {
        this.b.getClass();
        rdc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
