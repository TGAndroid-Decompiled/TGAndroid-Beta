package defpackage;
public final class ic3 extends gyb implements xz4 {
    public Throwable a;
    public byte b;
    public final pc3 c;

    public ic3(pc3 pc3Var, v03 v03Var) {
        super(1, v03Var);
        this.c = pc3Var;
    }

    @Override
    public final v03 create(v03 v03Var) {
        return new ic3(this.c, v03Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ic3) create((v03) obj)).invokeSuspend(fsc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
