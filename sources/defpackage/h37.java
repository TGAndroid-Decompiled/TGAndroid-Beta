package defpackage;
public final class h37 extends zye {
    public final zye e;
    public final nr5 f;
    public final nr5 g;

    public h37(zye zyeVar, nr5 nr5Var, nr5 nr5Var2) {
        this.e = zyeVar;
        this.f = nr5Var;
        this.g = nr5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        zye zyeVar = this.e;
        if (z && (obj2 = ((vd9) this.g).n.get(obj)) != null) {
            return zyeVar.b(obj2);
        }
        return zyeVar.b(obj);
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
    public final wye f(int i, wye wyeVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, wyeVar, z);
        if (z) {
            Object obj = wyeVar.a;
            nr5 nr5Var = this.g;
            if (obj != null && (str2 = (String) nr5Var.get(obj)) != null) {
                wyeVar.a = str2;
            }
            Object obj2 = wyeVar.b;
            if (obj2 != null && (str = (String) nr5Var.get(obj2)) != null) {
                wyeVar.b = str;
            }
        }
        return wyeVar;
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
    public final yye m(int i, yye yyeVar, long j) {
        String str;
        this.e.m(i, yyeVar, j);
        Object obj = yyeVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            yyeVar.a = str;
        }
        return yyeVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}
