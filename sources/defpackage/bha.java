package defpackage;
public final class bha extends pnb implements ov4 {
    public wu5 a;
    public dha b;
    public aha c;
    public ol4 d;
    public xga e;
    public gia f;
    public byte h;
    public final dha n;
    public final xga r;

    public bha(dha dhaVar, xga xgaVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.n = dhaVar;
        this.r = xgaVar;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new bha(this.n, this.r, bz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((bha) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bha.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
