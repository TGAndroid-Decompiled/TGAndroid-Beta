package defpackage;
public final class bja extends zpb implements gw4 {
    public ww5 a;
    public dja b;
    public aja c;
    public im4 d;
    public xia e;
    public hka f;
    public byte h;
    public final dja n;
    public final xia r;

    public bja(dja djaVar, xia xiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = djaVar;
        this.r = xiaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new bja(this.n, this.r, qz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((bja) create((l03) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bja.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
