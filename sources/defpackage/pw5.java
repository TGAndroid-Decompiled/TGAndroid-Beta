package defpackage;
public final class pw5 extends pg9 implements ft4 {
    public lo7 b;
    public gh2 c;
    public byte d;
    public Object e;
    public final tw5 f;

    public pw5(ix2 ix2Var, tw5 tw5Var) {
        super(2, ix2Var);
        this.f = tw5Var;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        pw5 pw5Var = new pw5(ix2Var, this.f);
        pw5Var.e = obj;
        return pw5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((pw5) create((taa) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
