package defpackage;
public final class ifa extends tlb implements zu4 {
    public gu5 a;
    public kfa b;
    public hfa c;
    public bl4 d;
    public efa e;
    public nga f;
    public byte h;
    public final kfa n;
    public final efa r;

    public ifa(kfa kfaVar, efa efaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = kfaVar;
        this.r = efaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new ifa(this.n, this.r, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ifa) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ifa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
