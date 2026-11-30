package defpackage;
public final class q83 extends vjb implements kt4 {
    public final byte a;
    public byte b;
    public final a93 c;

    public q83(a93 a93Var, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = a93Var;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                return new q83(a93Var, kx2Var, (byte) 0);
            default:
                return new q83(a93Var, kx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((q83) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((q83) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
