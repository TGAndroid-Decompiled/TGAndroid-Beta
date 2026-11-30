package defpackage;
public final class v07 extends qub {
    public final qub e;
    public final ep5 f;
    public final ep5 g;

    public v07(qub qubVar, ep5 ep5Var, ep5 ep5Var2) {
        this.e = qubVar;
        this.f = ep5Var;
        this.g = ep5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        qub qubVar = this.e;
        if (z && (obj2 = ((qb9) this.g).n.get(obj)) != null) {
            return qubVar.b(obj2);
        }
        return qubVar.b(obj);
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
    public final nub f(int i, nub nubVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, nubVar, z);
        if (z) {
            Object obj = nubVar.a;
            ep5 ep5Var = this.g;
            if (obj != null && (str2 = (String) ep5Var.get(obj)) != null) {
                nubVar.a = str2;
            }
            Object obj2 = nubVar.b;
            if (obj2 != null && (str = (String) ep5Var.get(obj2)) != null) {
                nubVar.b = str;
            }
        }
        return nubVar;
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
    public final pub m(int i, pub pubVar, long j) {
        String str;
        this.e.m(i, pubVar, j);
        Object obj = pubVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            pubVar.a = str;
        }
        return pubVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}
