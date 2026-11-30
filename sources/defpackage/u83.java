package defpackage;
public final class u83 extends vjb implements kt4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final a93 d;
    public final int e;
    public Object f;

    public u83(a93 a93Var, int i, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.d = a93Var;
        this.e = i;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        int i = this.e;
        a93 a93Var = this.d;
        switch (b) {
            case 0:
                u83 u83Var = new u83(a93Var, i, kx2Var, (byte) 0);
                u83Var.c = ((Boolean) obj).booleanValue();
                return u83Var;
            default:
                u83 u83Var2 = new u83(a93Var, i, kx2Var, (byte) 1);
                u83Var2.c = ((Boolean) obj).booleanValue();
                return u83Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((u83) create(bool, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((u83) create(bool, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
