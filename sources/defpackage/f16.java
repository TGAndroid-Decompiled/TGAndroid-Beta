package defpackage;
public final class f16 extends bm9 implements tv4 {
    public ku7 b;
    public wi2 c;
    public byte d;
    public Object e;
    public final j16 f;

    public f16(gz2 gz2Var, j16 j16Var) {
        super(2, gz2Var);
        this.f = j16Var;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        f16 f16Var = new f16(gz2Var, this.f);
        f16Var.e = obj;
        return f16Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((f16) create((gga) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f16.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
