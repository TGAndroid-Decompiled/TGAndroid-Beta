package defpackage;
public final class iq7 implements hc1, azc {
    public final jc1 a;
    public final jq7 b;

    public iq7(jq7 jq7Var, jc1 jc1Var) {
        this.b = jq7Var;
        this.a = jc1Var;
    }

    @Override
    public final void a(f8a f8aVar, int i) {
        this.a.a(f8aVar, i);
    }

    @Override
    public final yk9 b(Object obj, iw4 iw4Var) {
        jq7 jq7Var = this.b;
        ic1 ic1Var = new ic1(jq7Var, this);
        yk9 E = this.a.E((mjc) obj, ic1Var);
        if (E != null) {
            jq7.h.set(jq7Var, null);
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
