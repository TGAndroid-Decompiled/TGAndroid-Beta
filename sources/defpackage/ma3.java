package defpackage;
public final class ma3 extends hnb implements jv4 {
    public cf9 a;
    public byte b;
    public Object c;
    public final cf9 d;
    public final na3 e;
    public final Object f;
    public final boolean h;

    public ma3(cf9 cf9Var, na3 na3Var, Object obj, boolean z, wy2 wy2Var) {
        super(2, wy2Var);
        this.d = cf9Var;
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
        return ((ma3) create((sg4) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
