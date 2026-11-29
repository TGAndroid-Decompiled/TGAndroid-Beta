package defpackage;
public final class kx5 extends zg9 implements kt4 {
    public vo7 b;
    public fi2 c;
    public byte d;
    public Object e;
    public final ox5 f;

    public kx5(fy2 fy2Var, ox5 ox5Var) {
        super(2, fy2Var);
        this.f = ox5Var;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        kx5 kx5Var = new kx5(fy2Var, this.f);
        kx5Var.e = obj;
        return kx5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((kx5) create((zaa) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
