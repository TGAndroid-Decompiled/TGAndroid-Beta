package defpackage;
public final class mc7 extends lbc {
    public final lbc e;
    public final o06 f;
    public final o06 g;

    public mc7(lbc lbcVar, o06 o06Var, o06 o06Var2) {
        this.e = lbcVar;
        this.f = o06Var;
        this.g = o06Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        lbc lbcVar = this.e;
        if (z && (obj2 = ((yp9) this.g).n.get(obj)) != null) {
            return lbcVar.b(obj2);
        }
        return lbcVar.b(obj);
    }

    @Override
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override
    public final ibc f(int i, ibc ibcVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, ibcVar, z);
        if (z) {
            Object obj = ibcVar.a;
            o06 o06Var = this.g;
            if (obj != null && (str2 = (String) o06Var.get(obj)) != null) {
                ibcVar.a = str2;
            }
            Object obj2 = ibcVar.b;
            if (obj2 != null && (str = (String) o06Var.get(obj2)) != null) {
                ibcVar.b = str;
            }
        }
        return ibcVar;
    }

    @Override
    public final int h() {
        return this.e.h();
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        if (str == null) {
            return l;
        }
        return str;
    }

    @Override
    public final kbc m(int i, kbc kbcVar, long j) {
        String str;
        this.e.m(i, kbcVar, j);
        Object obj = kbcVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            kbcVar.a = str;
        }
        return kbcVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}
