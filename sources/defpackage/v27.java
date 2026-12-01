package defpackage;
public final class v27 extends cxb {
    public final cxb e;
    public final fr5 f;
    public final fr5 g;

    public v27(cxb cxbVar, fr5 fr5Var, fr5 fr5Var2) {
        this.e = cxbVar;
        this.f = fr5Var;
        this.g = fr5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        cxb cxbVar = this.e;
        if (z && (obj2 = ((be9) this.g).n.get(obj)) != null) {
            return cxbVar.b(obj2);
        }
        return cxbVar.b(obj);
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
    public final zwb f(int i, zwb zwbVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, zwbVar, z);
        if (z) {
            Object obj = zwbVar.a;
            fr5 fr5Var = this.g;
            if (obj != null && (str2 = (String) fr5Var.get(obj)) != null) {
                zwbVar.a = str2;
            }
            Object obj2 = zwbVar.b;
            if (obj2 != null && (str = (String) fr5Var.get(obj2)) != null) {
                zwbVar.b = str;
            }
        }
        return zwbVar;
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
    public final bxb m(int i, bxb bxbVar, long j) {
        String str;
        this.e.m(i, bxbVar, j);
        Object obj = bxbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            bxbVar.a = str;
        }
        return bxbVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}
