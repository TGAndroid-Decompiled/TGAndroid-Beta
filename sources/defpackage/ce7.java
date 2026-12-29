package defpackage;
public final class ce7 implements e4a {
    public final c05 a;
    public final o8f b;
    public final ob4 c;

    public ce7(o8f o8fVar, ob4 ob4Var, c05 c05Var) {
        this.b = o8fVar;
        ob4Var.getClass();
        this.c = ob4Var;
        this.a = c05Var;
    }

    @Override
    public final c05 a() {
        c05 c05Var = this.a;
        if (nu8.B(c05Var)) {
            return c05Var.i();
        }
        return ((a05) c05Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        h4a.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        n8f n8fVar = ((c05) obj).unknownFields;
        if (n8fVar.e) {
            n8fVar.e = false;
        }
        this.c.getClass();
        eu2.u(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        eu2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(c05 c05Var, c05 c05Var2) {
        this.b.getClass();
        if (!c05Var.unknownFields.equals(c05Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(c05 c05Var) {
        this.b.getClass();
        return c05Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, oag oagVar) {
        this.c.getClass();
        eu2.u(obj);
        throw null;
    }

    @Override
    public final int h(c05 c05Var) {
        this.b.getClass();
        n8f n8fVar = c05Var.unknownFields;
        int i = n8fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < n8fVar.a; i3++) {
            int h = sm2.h(n8fVar.b[i3] >>> 3) + sm2.g(2);
            int g = sm2.g(3);
            int size = ((h71) n8fVar.c[i3]).size();
            i2 += sm2.h(size) + size + g + h + (sm2.g(1) << 1);
        }
        n8fVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, bh0 bh0Var, nb4 nb4Var) {
        this.b.getClass();
        o8f.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
