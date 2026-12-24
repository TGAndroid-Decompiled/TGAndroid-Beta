package defpackage;
public final class ala extends lsb implements ow4 {
    public jx5 a;
    public cla b;
    public zka c;
    public dm4 d;
    public wka e;
    public hma f;
    public byte h;
    public final cla n;
    public final wka r;

    public ala(cla claVar, wka wkaVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.n = claVar;
        this.r = wkaVar;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new ala(this.n, this.r, nz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ala) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ala.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
