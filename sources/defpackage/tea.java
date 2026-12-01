package defpackage;
public final class tea extends alb implements hu4 {
    public nt5 a;
    public vea b;
    public sea c;
    public ik4 d;
    public pea e;
    public yfa f;
    public byte h;
    public final vea n;
    public final pea r;

    public tea(vea veaVar, pea peaVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.n = veaVar;
        this.r = peaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new tea(this.n, this.r, dy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((tea) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tea.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
