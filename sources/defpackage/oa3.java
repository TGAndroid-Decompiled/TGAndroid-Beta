package defpackage;
public final class oa3 extends lqb implements lx4 {
    public ki9 a;
    public byte b;
    public Object c;
    public final ki9 d;
    public final pa3 e;
    public final Object f;
    public final boolean h;

    public oa3(ki9 ki9Var, pa3 pa3Var, Object obj, boolean z, wy2 wy2Var) {
        super(2, wy2Var);
        this.d = ki9Var;
        this.e = pa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        oa3 oa3Var = new oa3(this.d, this.e, this.f, this.h, wy2Var);
        oa3Var.c = obj;
        return oa3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((oa3) create((ki4) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
