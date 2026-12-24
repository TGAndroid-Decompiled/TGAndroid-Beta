package defpackage;
public final class nd3 extends i0c implements q15 {
    public final byte a;
    public byte b;
    public boolean c;
    public final td3 d;
    public final int e;
    public Object f;

    public nd3(td3 td3Var, int i, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.d = td3Var;
        this.e = i;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        int i = this.e;
        td3 td3Var = this.d;
        switch (b) {
            case 0:
                nd3 nd3Var = new nd3(td3Var, i, x13Var, (byte) 0);
                nd3Var.c = ((Boolean) obj).booleanValue();
                return nd3Var;
            default:
                nd3 nd3Var2 = new nd3(td3Var, i, x13Var, (byte) 1);
                nd3Var2.c = ((Boolean) obj).booleanValue();
                return nd3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((nd3) create(bool, x13Var)).invokeSuspend(nucVar);
            default:
                return ((nd3) create(bool, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
