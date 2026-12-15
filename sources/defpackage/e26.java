package defpackage;
public final class e26 extends cn9 implements jw4 {
    public av7 b;
    public ij2 c;
    public byte d;
    public Object e;
    public final i26 f;

    public e26(qz2 qz2Var, i26 i26Var) {
        super(2, qz2Var);
        this.f = i26Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        e26 e26Var = new e26(qz2Var, this.f);
        e26Var.e = obj;
        return e26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((e26) create((jha) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e26.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
