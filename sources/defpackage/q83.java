package defpackage;
public final class q83 extends oib implements rs4 {
    public Throwable a;
    public byte b;
    public final x83 c;

    public q83(x83 x83Var, ix2 ix2Var) {
        super(1, ix2Var);
        this.c = x83Var;
    }

    @Override
    public final ix2 create(ix2 ix2Var) {
        return new q83(this.c, ix2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((q83) create((ix2) obj)).invokeSuspend(xbc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
