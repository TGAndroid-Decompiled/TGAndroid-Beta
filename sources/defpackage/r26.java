package defpackage;
public final class r26 extends hm9 implements kx4 {
    public ev7 b;
    public si2 c;
    public byte d;
    public Object e;
    public final v26 f;

    public r26(uy2 uy2Var, v26 v26Var) {
        super(2, uy2Var);
        this.f = v26Var;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        r26 r26Var = new r26(uy2Var, this.f);
        r26Var.e = obj;
        return r26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((r26) create((mga) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r26.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
