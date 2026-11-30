package defpackage;
public final class gl7 implements va1, hrc {
    public final xa1 a;
    public final hl7 b;

    public gl7(hl7 hl7Var, xa1 xa1Var) {
        this.b = hl7Var;
        this.a = xa1Var;
    }

    @Override
    public final void a(s1a s1aVar, int i) {
        this.a.a(s1aVar, i);
    }

    @Override
    public final px5 b(Object obj, ht4 ht4Var) {
        hl7 hl7Var = this.b;
        wa1 wa1Var = new wa1(hl7Var, this);
        px5 E = this.a.E((xbc) obj, wa1Var);
        if (E != null) {
            hl7.h.set(hl7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final vx2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
