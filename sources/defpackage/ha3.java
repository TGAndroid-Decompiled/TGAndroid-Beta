package defpackage;
public final class ha3 extends dob implements ww4 {
    public Throwable a;
    public byte b;
    public final oa3 c;

    public ha3(oa3 oa3Var, uy2 uy2Var) {
        super(1, uy2Var);
        this.c = oa3Var;
    }

    @Override
    public final uy2 create(uy2 uy2Var) {
        return new ha3(this.c, uy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ha3) create((uy2) obj)).invokeSuspend(j4f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
