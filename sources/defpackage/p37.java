package defpackage;
public final class p37 extends wxb {
    public final wxb e;
    public final as5 f;
    public final as5 g;

    public p37(wxb wxbVar, as5 as5Var, as5 as5Var2) {
        this.e = wxbVar;
        this.f = as5Var;
        this.g = as5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        wxb wxbVar = this.e;
        if (z && (obj2 = ((se9) this.g).n.get(obj)) != null) {
            return wxbVar.b(obj2);
        }
        return wxbVar.b(obj);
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
    public final txb f(int i, txb txbVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, txbVar, z);
        if (z) {
            Object obj = txbVar.a;
            as5 as5Var = this.g;
            if (obj != null && (str2 = (String) as5Var.get(obj)) != null) {
                txbVar.a = str2;
            }
            Object obj2 = txbVar.b;
            if (obj2 != null && (str = (String) as5Var.get(obj2)) != null) {
                txbVar.b = str;
            }
        }
        return txbVar;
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
    public final vxb m(int i, vxb vxbVar, long j) {
        String str;
        this.e.m(i, vxbVar, j);
        Object obj = vxbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            vxbVar.a = str;
        }
        return vxbVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}
