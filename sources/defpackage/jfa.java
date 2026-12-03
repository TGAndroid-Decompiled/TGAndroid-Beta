package defpackage;
public final class jfa extends ulb implements bv4 {
    public iu5 a;
    public lfa b;
    public ifa c;
    public cl4 d;
    public ffa e;
    public oga f;
    public byte h;
    public final lfa n;
    public final ffa r;

    public jfa(lfa lfaVar, ffa ffaVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.n = lfaVar;
        this.r = ffaVar;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new jfa(this.n, this.r, xy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((jfa) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jfa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
