package defpackage;
public final class p93 extends yib implements ws4 {
    public Throwable a;
    public byte b;
    public final w93 c;

    public p93(w93 w93Var, fy2 fy2Var) {
        super(1, fy2Var);
        this.c = w93Var;
    }

    @Override
    public final fy2 create(fy2 fy2Var) {
        return new p93(this.c, fy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((p93) create((fy2) obj)).invokeSuspend(icc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
