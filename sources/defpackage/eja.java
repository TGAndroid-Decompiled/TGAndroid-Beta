package defpackage;
public final class eja extends fqb implements jw4 {
    public zw5 a;
    public gja b;
    public dja c;
    public jm4 d;
    public aja e;
    public kka f;
    public byte h;
    public final gja n;
    public final aja r;

    public eja(gja gjaVar, aja ajaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = gjaVar;
        this.r = ajaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new eja(this.n, this.r, qz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((eja) create((l03) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eja.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
