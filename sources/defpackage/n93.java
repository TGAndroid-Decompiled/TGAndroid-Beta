package defpackage;
public final class n93 extends blb implements st4 {
    public Throwable a;
    public byte b;
    public final u93 c;

    public n93(u93 u93Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.c = u93Var;
    }

    @Override
    public final dy2 create(dy2 dy2Var) {
        return new n93(this.c, dy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((n93) create((dy2) obj)).invokeSuspend(lec.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
