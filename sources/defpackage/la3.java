package defpackage;
public final class la3 extends pnb implements av4 {
    public Throwable a;
    public byte b;
    public final sa3 c;

    public la3(sa3 sa3Var, bz2 bz2Var) {
        super(1, bz2Var);
        this.c = sa3Var;
    }

    @Override
    public final bz2 create(bz2 bz2Var) {
        return new la3(this.c, bz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((la3) create((bz2) obj)).invokeSuspend(chc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
