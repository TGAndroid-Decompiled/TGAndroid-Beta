package defpackage;

import java.util.List;
public final class m87 implements m94 {
    public final m94 a;
    public final z9c b;

    public m87(m94 m94Var, z9c z9cVar) {
        this.a = m94Var;
        this.b = z9cVar;
    }

    @Override
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override
    public final void b(long j, long j2, long j3, List list, bs6[] bs6VarArr) {
        this.a.b(j, j2, j3, list, bs6VarArr);
    }

    @Override
    public final z9c c() {
        return this.b;
    }

    @Override
    public final int d() {
        return this.a.d();
    }

    @Override
    public final int e(sr4 sr4Var) {
        return this.a.u(this.b.a(sr4Var));
    }

    @Override
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof m87)) {
            return this.b.equals(((m87) obj).b);
        }
        return false;
    }

    @Override
    public final void f() {
        this.a.f();
    }

    @Override
    public final boolean g(long j, pj2 pj2Var, List list) {
        return this.a.g(j, pj2Var, list);
    }

    @Override
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override
    public final sr4 i(int i) {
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
    public final sr4 n() {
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
        if (!(obj instanceof m87)) {
            return false;
        }
        return this.a.equals(((m87) obj).a);
    }
}
