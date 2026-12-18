package defpackage;
public final class bra extends gyb implements l05 {
    public w16 a;
    public dra b;
    public ara c;
    public aq4 d;
    public xqa e;
    public gsa f;
    public byte h;
    public final dra n;
    public final xqa r;

    public bra(dra draVar, xqa xqaVar, v03 v03Var) {
        super(2, v03Var);
        this.n = draVar;
        this.r = xqaVar;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        return new bra(this.n, this.r, v03Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((bra) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bra.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
