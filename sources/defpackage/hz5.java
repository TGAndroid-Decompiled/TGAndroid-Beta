package defpackage;
public final class hz5 extends ni9 implements vu4 {
    public cs7 b;
    public gh2 c;
    public byte d;
    public Object e;
    public final lz5 f;

    public hz5(hx2 hx2Var, lz5 lz5Var) {
        super(2, hx2Var);
        this.f = lz5Var;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        hz5 hz5Var = new hz5(hx2Var, this.f);
        hz5Var.e = obj;
        return hz5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((hz5) create((zba) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
