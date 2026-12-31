package defpackage;
public final class t83 extends ajb implements hu4 {
    public Throwable a;
    public byte b;
    public final a93 c;

    public t83(a93 a93Var, hx2 hx2Var) {
        super(1, hx2Var);
        this.c = a93Var;
    }

    @Override
    public final hx2 create(hx2 hx2Var) {
        return new t83(this.c, hx2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((t83) create((hx2) obj)).invokeSuspend(fgf.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
