package defpackage;
public final class na3 extends ulb implements bv4 {
    public xd9 a;
    public byte b;
    public Object c;
    public final xd9 d;
    public final oa3 e;
    public final Object f;
    public final boolean h;

    public na3(xd9 xd9Var, oa3 oa3Var, Object obj, boolean z, xy2 xy2Var) {
        super(2, xy2Var);
        this.d = xd9Var;
        this.e = oa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        na3 na3Var = new na3(this.d, this.e, this.f, this.h, xy2Var);
        na3Var.c = obj;
        return na3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((na3) create((jg4) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
