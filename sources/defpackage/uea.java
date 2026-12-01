package defpackage;
public final class uea extends blb implements gu4 {
    public mt5 a;
    public wea b;
    public tea c;
    public ik4 d;
    public qea e;
    public zfa f;
    public byte h;
    public final wea n;
    public final qea r;

    public uea(wea weaVar, qea qeaVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.n = weaVar;
        this.r = qeaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new uea(this.n, this.r, dy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((uea) create((yy2) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uea.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
