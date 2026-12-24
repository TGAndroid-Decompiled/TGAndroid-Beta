package defpackage;
public final class ssa extends i0c implements q15 {
    public d36 a;
    public usa b;
    public rsa c;
    public hr4 d;
    public osa e;
    public yta f;
    public byte h;
    public final usa n;
    public final osa r;

    public ssa(usa usaVar, osa osaVar, x13 x13Var) {
        super(2, x13Var);
        this.n = usaVar;
        this.r = osaVar;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        return new ssa(this.n, this.r, x13Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ssa) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ssa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
