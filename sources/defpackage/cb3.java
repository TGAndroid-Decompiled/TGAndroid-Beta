package defpackage;
public final class cb3 extends dqb implements tv4 {
    public Throwable a;
    public byte b;
    public final jb3 c;

    public cb3(jb3 jb3Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.c = jb3Var;
    }

    @Override
    public final qz2 create(qz2 qz2Var) {
        return new cb3(this.c, qz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((cb3) create((qz2) obj)).invokeSuspend(ojc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
