package defpackage;
public final class fq7 implements hc1, ryc {
    public final jc1 a;
    public final gq7 b;

    public fq7(gq7 gq7Var, jc1 jc1Var) {
        this.b = gq7Var;
        this.a = jc1Var;
    }

    @Override
    public final void a(c8a c8aVar, int i) {
        this.a.a(c8aVar, i);
    }

    @Override
    public final vk9 b(Object obj, gw4 gw4Var) {
        gq7 gq7Var = this.b;
        ic1 ic1Var = new ic1(gq7Var, this);
        vk9 E = this.a.E((fjc) obj, ic1Var);
        if (E != null) {
            gq7.h.set(gq7Var, null);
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
