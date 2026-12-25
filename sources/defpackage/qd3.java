package defpackage;
public final class qd3 extends bzb implements o15 {
    public dp9 a;
    public byte b;
    public Object c;
    public final dp9 d;
    public final rd3 e;
    public final Object f;
    public final boolean h;

    public qd3(dp9 dp9Var, rd3 rd3Var, Object obj, boolean z, v13 v13Var) {
        super(2, v13Var);
        this.d = dp9Var;
        this.e = rd3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        qd3 qd3Var = new qd3(this.d, this.e, this.f, this.h, v13Var);
        qd3Var.c = obj;
        return qd3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((qd3) create((hm4) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
