package defpackage;

import java.util.List;
public final class j67 implements k84 {
    public final k84 a;
    public final t6c b;

    public j67(k84 k84Var, t6c t6cVar) {
        this.a = k84Var;
        this.b = t6cVar;
    }

    @Override
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override
    public final void b(long j, long j2, long j3, List list, lp6[] lp6VarArr) {
        this.a.b(j, j2, j3, list, lp6VarArr);
    }

    @Override
    public final t6c c() {
        return this.b;
    }

    @Override
    public final int d() {
        return this.a.d();
    }

    @Override
    public final int e(jq4 jq4Var) {
        return this.a.u(this.b.a(jq4Var));
    }

    @Override
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof j67)) {
            return this.b.equals(((j67) obj).b);
        }
        return false;
    }

    @Override
    public final void f() {
        this.a.f();
    }

    @Override
    public final boolean g(long j, ti2 ti2Var, List list) {
        return this.a.g(j, ti2Var, list);
    }

    @Override
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override
    public final jq4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override
    public final void l() {
        this.a.l();
    }

    @Override
    public final int length() {
        return this.a.length();
    }

    @Override
    public final int m() {
        return this.a.m();
    }

    @Override
    public final jq4 n() {
        return this.b.d[this.a.m()];
    }

    @Override
    public final int o() {
        return this.a.o();
    }

    @Override
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override
    public final void q(float f) {
        this.a.q(f);
    }

    @Override
    public final Object r() {
        return this.a.r();
    }

    @Override
    public final void s() {
        this.a.s();
    }

    @Override
    public final void t() {
        this.a.t();
    }

    @Override
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j67)) {
            return false;
        }
        return this.a.equals(((j67) obj).a);
    }
}
