package defpackage;
public final class ma3 extends tlb implements zu4 {
    public wd9 a;
    public byte b;
    public Object c;
    public final wd9 d;
    public final na3 e;
    public final Object f;
    public final boolean h;

    public ma3(wd9 wd9Var, na3 na3Var, Object obj, boolean z, wy2 wy2Var) {
        super(2, wy2Var);
        this.d = wd9Var;
        this.e = na3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        ma3 ma3Var = new ma3(this.d, this.e, this.f, this.h, wy2Var);
        ma3Var.c = obj;
        return ma3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ma3) create((hg4) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
