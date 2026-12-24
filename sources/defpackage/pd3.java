package defpackage;
public final class pd3 extends i0c implements c15 {
    public final byte a = 0;
    public byte b;
    public final td3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public pd3(fq9 fq9Var, td3 td3Var, dq9 dq9Var, x13 x13Var) {
        super(1, x13Var);
        this.e = fq9Var;
        this.c = td3Var;
        this.f = dq9Var;
    }

    @Override
    public final x13 create(x13 x13Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        td3 td3Var = this.c;
        switch (b) {
            case 0:
                return new pd3((fq9) obj2, td3Var, (dq9) obj, x13Var);
            default:
                return new pd3(td3Var, (k23) obj2, (q15) obj, x13Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        x13 x13Var = (x13) obj;
        switch (b) {
            case 0:
                return ((pd3) create(x13Var)).invokeSuspend(nucVar);
            default:
                return ((pd3) create(x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public pd3(td3 td3Var, k23 k23Var, q15 q15Var, x13 x13Var) {
        super(1, x13Var);
        this.c = td3Var;
        this.e = k23Var;
        this.f = q15Var;
    }
}
