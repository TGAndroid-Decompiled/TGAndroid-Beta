package defpackage;
public final class sd3 extends i0c implements q15 {
    public dq9 a;
    public byte b;
    public Object c;
    public final dq9 d;
    public final td3 e;
    public final Object f;
    public final boolean h;

    public sd3(dq9 dq9Var, td3 td3Var, Object obj, boolean z, x13 x13Var) {
        super(2, x13Var);
        this.d = dq9Var;
        this.e = td3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        sd3 sd3Var = new sd3(this.d, this.e, this.f, this.h, x13Var);
        sd3Var.c = obj;
        return sd3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((sd3) create((jm4) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
