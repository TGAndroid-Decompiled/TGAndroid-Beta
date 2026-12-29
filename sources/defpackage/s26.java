package defpackage;
public final class s26 extends ao9 implements lx4 {
    public kw7 b;
    public ti2 c;
    public byte d;
    public Object e;
    public final w26 f;

    public s26(wy2 wy2Var, w26 w26Var) {
        super(2, wy2Var);
        this.f = w26Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        s26 s26Var = new s26(wy2Var, this.f);
        s26Var.e = obj;
        return s26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((s26) create((gia) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s26.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
