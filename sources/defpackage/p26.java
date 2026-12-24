package defpackage;
public final class p26 extends zo9 implements ow4 {
    public dw7 b;
    public ij2 c;
    public byte d;
    public Object e;
    public final t26 f;

    public p26(nz2 nz2Var, t26 t26Var) {
        super(2, nz2Var);
        this.f = t26Var;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        p26 p26Var = new p26(nz2Var, this.f);
        p26Var.e = obj;
        return p26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((p26) create((fja) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p26.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
