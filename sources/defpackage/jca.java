package defpackage;
public final class jca extends oib implements ft4 {
    public nr5 a;
    public lca b;
    public ica c;
    public gj4 d;
    public fca e;
    public oda f;
    public byte h;
    public final lca n;
    public final fca r;

    public jca(lca lcaVar, fca fcaVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.n = lcaVar;
        this.r = fcaVar;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new jca(this.n, this.r, ix2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((jca) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jca.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
