package defpackage;
public final class b26 extends zm9 implements gw4 {
    public xu7 b;
    public ij2 c;
    public byte d;
    public Object e;
    public final f26 f;

    public b26(qz2 qz2Var, f26 f26Var) {
        super(2, qz2Var);
        this.f = f26Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        b26 b26Var = new b26(qz2Var, this.f);
        b26Var.e = obj;
        return b26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((b26) create((gha) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b26.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
