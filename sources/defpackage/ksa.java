package defpackage;
public final class ksa extends b0c implements k15 {
    public v26 a;
    public msa b;
    public jsa c;
    public yq4 d;
    public gsa e;
    public rta f;
    public byte h;
    public final msa n;
    public final gsa r;

    public ksa(msa msaVar, gsa gsaVar, p13 p13Var) {
        super(2, p13Var);
        this.n = msaVar;
        this.r = gsaVar;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        return new ksa(this.n, this.r, p13Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ksa) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ksa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
