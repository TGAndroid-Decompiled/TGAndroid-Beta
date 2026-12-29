package defpackage;
public final class ia3 extends lqb implements xw4 {
    public Throwable a;
    public byte b;
    public final pa3 c;

    public ia3(pa3 pa3Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = pa3Var;
    }

    @Override
    public final wy2 create(wy2 wy2Var) {
        return new ia3(this.c, wy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ia3) create((wy2) obj)).invokeSuspend(a8f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
