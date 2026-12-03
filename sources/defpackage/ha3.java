package defpackage;
public final class ha3 extends ulb implements nu4 {
    public Throwable a;
    public byte b;
    public final oa3 c;

    public ha3(oa3 oa3Var, xy2 xy2Var) {
        super(1, xy2Var);
        this.c = oa3Var;
    }

    @Override
    public final xy2 create(xy2 xy2Var) {
        return new ha3(this.c, xy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ha3) create((xy2) obj)).invokeSuspend(gfc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
