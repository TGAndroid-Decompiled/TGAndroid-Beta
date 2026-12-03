package defpackage;
public final class ga3 extends tlb implements lu4 {
    public Throwable a;
    public byte b;
    public final na3 c;

    public ga3(na3 na3Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = na3Var;
    }

    @Override
    public final wy2 create(wy2 wy2Var) {
        return new ga3(this.c, wy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ga3) create((wy2) obj)).invokeSuspend(ffc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
