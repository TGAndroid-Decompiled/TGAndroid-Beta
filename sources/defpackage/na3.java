package defpackage;
public final class na3 extends dob implements kx4 {
    public sg9 a;
    public byte b;
    public Object c;
    public final sg9 d;
    public final oa3 e;
    public final Object f;
    public final boolean h;

    public na3(sg9 sg9Var, oa3 oa3Var, Object obj, boolean z, uy2 uy2Var) {
        super(2, uy2Var);
        this.d = sg9Var;
        this.e = oa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        na3 na3Var = new na3(this.d, this.e, this.f, this.h, uy2Var);
        na3Var.c = obj;
        return na3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((na3) create((ji4) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
