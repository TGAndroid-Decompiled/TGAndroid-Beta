package defpackage;
public final class kz5 extends pj9 implements zu4 {
    public kr7 b;
    public ni2 c;
    public byte d;
    public Object e;
    public final oz5 f;

    public kz5(wy2 wy2Var, oz5 oz5Var) {
        super(2, wy2Var);
        this.f = oz5Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        kz5 kz5Var = new kz5(wy2Var, this.f);
        kz5Var.e = obj;
        return kz5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((kz5) create((sda) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
