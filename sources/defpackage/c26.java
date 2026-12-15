package defpackage;
public final class c26 extends an9 implements hw4 {
    public yu7 b;
    public ij2 c;
    public byte d;
    public Object e;
    public final g26 f;

    public c26(qz2 qz2Var, g26 g26Var) {
        super(2, qz2Var);
        this.f = g26Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        c26 c26Var = new c26(qz2Var, this.f);
        c26Var.e = obj;
        return c26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((c26) create((hha) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c26.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
