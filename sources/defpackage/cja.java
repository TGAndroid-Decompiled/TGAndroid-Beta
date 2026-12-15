package defpackage;
public final class cja extends dqb implements hw4 {
    public xw5 a;
    public eja b;
    public bja c;
    public jm4 d;
    public yia e;
    public ika f;
    public byte h;
    public final eja n;
    public final yia r;

    public cja(eja ejaVar, yia yiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = ejaVar;
        this.r = yiaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new cja(this.n, this.r, qz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((cja) create((l03) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cja.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
