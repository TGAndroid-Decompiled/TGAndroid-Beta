package defpackage;
public final class lz5 extends qj9 implements av4 {
    public lr7 b;
    public ni2 c;
    public byte d;
    public Object e;
    public final pz5 f;

    public lz5(wy2 wy2Var, pz5 pz5Var) {
        super(2, wy2Var);
        this.f = pz5Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        lz5 lz5Var = new lz5(wy2Var, this.f);
        lz5Var.e = obj;
        return lz5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((lz5) create((tda) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
