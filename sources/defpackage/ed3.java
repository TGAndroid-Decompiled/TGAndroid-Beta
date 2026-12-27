package defpackage;
public final class ed3 extends b0c implements w05 {
    public Throwable a;
    public byte b;
    public final ld3 c;

    public ed3(ld3 ld3Var, p13 p13Var) {
        super(1, p13Var);
        this.c = ld3Var;
    }

    @Override
    public final p13 create(p13 p13Var) {
        return new ed3(this.c, p13Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ed3) create((p13) obj)).invokeSuspend(rde.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
