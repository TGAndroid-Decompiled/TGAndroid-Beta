package defpackage;
public final class qga extends hnb implements jv4 {
    public pu5 a;
    public sga b;
    public pga c;
    public ml4 d;
    public mga e;
    public vha f;
    public byte h;
    public final sga n;
    public final mga r;

    public qga(sga sgaVar, mga mgaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = sgaVar;
        this.r = mgaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new qga(this.n, this.r, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((qga) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qga.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
