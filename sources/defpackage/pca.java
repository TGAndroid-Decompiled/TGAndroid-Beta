package defpackage;
public final class pca extends yib implements kt4 {
    public is5 a;
    public rca b;
    public oca c;
    public oj4 d;
    public lca e;
    public uda f;
    public byte h;
    public final rca n;
    public final lca r;

    public pca(rca rcaVar, lca lcaVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.n = rcaVar;
        this.r = lcaVar;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new pca(this.n, this.r, fy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((pca) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pca.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
