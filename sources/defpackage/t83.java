package defpackage;
public final class t83 extends vjb implements ws4 {
    public Throwable a;
    public byte b;
    public final a93 c;

    public t83(a93 a93Var, kx2 kx2Var) {
        super(1, kx2Var);
        this.c = a93Var;
    }

    @Override
    public final kx2 create(kx2 kx2Var) {
        return new t83(this.c, kx2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((t83) create((kx2) obj)).invokeSuspend(edc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
