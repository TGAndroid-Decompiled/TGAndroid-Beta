package defpackage;
public final class mz5 extends qj9 implements bv4 {
    public lr7 b;
    public oi2 c;
    public byte d;
    public Object e;
    public final qz5 f;

    public mz5(xy2 xy2Var, qz5 qz5Var) {
        super(2, xy2Var);
        this.f = qz5Var;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        mz5 mz5Var = new mz5(xy2Var, this.f);
        mz5Var.e = obj;
        return mz5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((mz5) create((tda) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
