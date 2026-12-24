package defpackage;
public final class jd3 extends i0c implements q15 {
    public final byte a;
    public byte b;
    public final td3 c;

    public jd3(td3 td3Var, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = td3Var;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        td3 td3Var = this.c;
        switch (b) {
            case 0:
                return new jd3(td3Var, x13Var, (byte) 0);
            default:
                return new jd3(td3Var, x13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((jd3) create(s23Var, x13Var)).invokeSuspend(nucVar);
            default:
                return ((jd3) create(s23Var, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
