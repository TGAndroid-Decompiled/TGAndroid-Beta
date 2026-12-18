package defpackage;
public final class kac implements x57, w57 {
    public final x57 a;
    public final long b;
    public w57 c;

    public kac(x57 x57Var, long j) {
        this.a = x57Var;
        this.b = j;
    }

    @Override
    public final void V(ipa ipaVar) {
        x57 x57Var = (x57) ipaVar;
        w57 w57Var = this.c;
        w57Var.getClass();
        w57Var.V(this);
    }

    @Override
    public final long c(long j) {
        long j2;
        int i = (j > Long.MIN_VALUE ? 1 : (j == Long.MIN_VALUE ? 0 : -1));
        long j3 = this.b;
        if (i == 0) {
            j2 = Long.MIN_VALUE;
        } else {
            j2 = j - j3;
        }
        long c = this.a.c(j2);
        if (c == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return c + j3;
    }

    @Override
    public final long e(id4[] id4VarArr, boolean[] zArr, o9a[] o9aVarArr, boolean[] zArr2, long j) {
        o9a[] o9aVarArr2 = new o9a[o9aVarArr.length];
        int i = 0;
        while (true) {
            o9a o9aVar = null;
            if (i >= o9aVarArr.length) {
                break;
            }
            jac jacVar = (jac) o9aVarArr[i];
            if (jacVar != null) {
                o9aVar = jacVar.a;
            }
            o9aVarArr2[i] = o9aVar;
            i++;
        }
        x57 x57Var = this.a;
        long j2 = this.b;
        long e = x57Var.e(id4VarArr, zArr, o9aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < o9aVarArr.length; i2++) {
            o9a o9aVar2 = o9aVarArr2[i2];
            if (o9aVar2 == null) {
                o9aVarArr[i2] = null;
            } else {
                o9a o9aVar3 = o9aVarArr[i2];
                if (o9aVar3 == null || ((jac) o9aVar3).a != o9aVar2) {
                    o9aVarArr[i2] = new jac(o9aVar2, j2);
                }
            }
        }
        return e + j2;
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final void h() {
        String str = ovc.a;
        this.a.h();
    }

    @Override
    public final long i() {
        long i = this.a.i();
        if (i == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return i + this.b;
    }

    @Override
    public final long j(long j, tfa tfaVar) {
        long j2 = this.b;
        return this.a.j(j - j2, tfaVar) + j2;
    }

    @Override
    public final void l() {
        this.a.l();
    }

    @Override
    public final long m(long j) {
        long j2 = this.b;
        return this.a.m(j - j2) + j2;
    }

    @Override
    public final void n(long j) {
        this.a.n(j - this.b);
    }

    @Override
    public final long q() {
        long q = this.a.q();
        if (q == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return q + this.b;
    }

    @Override
    public final void r(x57 x57Var) {
        w57 w57Var = this.c;
        w57Var.getClass();
        w57Var.r(this);
    }

    @Override
    public final void s(w57 w57Var, long j) {
        this.c = w57Var;
        this.a.s(this, j - this.b);
    }

    @Override
    public final okc t() {
        return this.a.t();
    }

    @Override
    public final boolean u(wm6 wm6Var) {
        ?? obj = new Object();
        long j = wm6Var.a;
        obj.b = wm6Var.b;
        obj.c = wm6Var.c;
        obj.a = j - this.b;
        return this.a.u(new wm6(obj));
    }

    @Override
    public final long v() {
        long v = this.a.v();
        if (v == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return v + this.b;
    }

    @Override
    public final void w(long j) {
        this.a.w(j - this.b);
    }
}
