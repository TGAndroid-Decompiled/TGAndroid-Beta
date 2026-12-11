package defpackage;
public final class oa3 extends hob implements dv4 {
    public Throwable a;
    public byte b;
    public final va3 c;

    public oa3(va3 va3Var, dz2 dz2Var) {
        super(1, dz2Var);
        this.c = va3Var;
    }

    @Override
    public final dz2 create(dz2 dz2Var) {
        return new oa3(this.c, dz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((oa3) create((dz2) obj)).invokeSuspend(mhc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
