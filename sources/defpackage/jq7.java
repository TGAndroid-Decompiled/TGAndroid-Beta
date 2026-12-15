package defpackage;
public final class jq7 implements hc1, czc {
    public final jc1 a;
    public final kq7 b;

    public jq7(kq7 kq7Var, jc1 jc1Var) {
        this.b = kq7Var;
        this.a = jc1Var;
    }

    @Override
    public final void a(g8a g8aVar, int i) {
        this.a.a(g8aVar, i);
    }

    @Override
    public final zk9 b(Object obj, jw4 jw4Var) {
        kq7 kq7Var = this.b;
        ic1 ic1Var = new ic1(kq7Var, this);
        zk9 E = this.a.E((ojc) obj, ic1Var);
        if (E != null) {
            kq7.h.set(kq7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final d03 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
