package defpackage;
public final class v93 extends yib implements kt4 {
    public fb9 a;
    public byte b;
    public Object c;
    public final fb9 d;
    public final w93 e;
    public final Object f;
    public final boolean h;

    public v93(fb9 fb9Var, w93 w93Var, Object obj, boolean z, fy2 fy2Var) {
        super(2, fy2Var);
        this.d = fb9Var;
        this.e = w93Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        v93 v93Var = new v93(this.d, this.e, this.f, this.h, fy2Var);
        v93Var.c = obj;
        return v93Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((v93) create((se4) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
