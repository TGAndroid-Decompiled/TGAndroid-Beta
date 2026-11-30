package defpackage;

import java.util.List;
public final class j47 implements n74 {
    public final n74 a;
    public final k4c b;

    public j47(n74 n74Var, k4c k4cVar) {
        this.a = n74Var;
        this.b = k4cVar;
    }

    @Override
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override
    public final void b(long j, long j2, long j3, List list, ln6[] ln6VarArr) {
        this.a.b(j, j2, j3, list, ln6VarArr);
    }

    @Override
    public final k4c c() {
        return this.b;
    }

    @Override
    public final int d() {
        return this.a.d();
    }

    @Override
    public final int e(ip4 ip4Var) {
        return this.a.u(this.b.a(ip4Var));
    }

    @Override
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof j47)) {
            return this.b.equals(((j47) obj).b);
        }
        return false;
    }

    @Override
    public final void f() {
        this.a.f();
    }

    @Override
    public final boolean g(long j, zh2 zh2Var, List list) {
        return this.a.g(j, zh2Var, list);
    }

    @Override
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override
    public final ip4 i(int i) {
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
    public final ip4 n() {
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
        if (!(obj instanceof j47)) {
            return false;
        }
        return this.a.equals(((j47) obj).a);
    }
}
