package defpackage;
public final class ge7 implements z4a {
    public final gz4 a;
    public final smc b;
    public final sa4 c;

    public ge7(smc smcVar, sa4 sa4Var, gz4 gz4Var) {
        this.b = smcVar;
        sa4Var.getClass();
        this.c = sa4Var;
        this.a = gz4Var;
    }

    @Override
    public final gz4 a() {
        gz4 gz4Var = this.a;
        if (vu8.B(gz4Var)) {
            return gz4Var.i();
        }
        return ((ez4) gz4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        c5a.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        rmc rmcVar = ((gz4) obj).unknownFields;
        if (rmcVar.e) {
            rmcVar.e = false;
        }
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override
    public final boolean e(gz4 gz4Var, gz4 gz4Var2) {
        this.b.getClass();
        if (!gz4Var.unknownFields.equals(gz4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(gz4 gz4Var) {
        this.b.getClass();
        return gz4Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, mnd mndVar) {
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override
    public final int h(gz4 gz4Var) {
        this.b.getClass();
        rmc rmcVar = gz4Var.unknownFields;
        int i = rmcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rmcVar.a; i3++) {
            int h = hn2.h(rmcVar.b[i3] >>> 3) + hn2.g(2);
            int g = hn2.g(3);
            int size = ((w61) rmcVar.c[i3]).size();
            i2 += hn2.h(size) + size + g + h + (hn2.g(1) << 1);
        }
        rmcVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, lg0 lg0Var, ra4 ra4Var) {
        this.b.getClass();
        smc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
