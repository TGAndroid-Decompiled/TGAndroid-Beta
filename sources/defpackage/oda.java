package defpackage;
public final class oda extends ajb implements vu4 {
    public wt5 a;
    public qda b;
    public nda c;
    public rk4 d;
    public kda e;
    public rea f;
    public byte h;
    public final qda n;
    public final kda r;

    public oda(qda qdaVar, kda kdaVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.n = qdaVar;
        this.r = kdaVar;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new oda(this.n, this.r, hx2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((oda) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oda.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
