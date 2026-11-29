package defpackage;
public final class m93 extends yib implements kt4 {
    public final byte a;
    public byte b;
    public final w93 c;

    public m93(w93 w93Var, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = w93Var;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        w93 w93Var = this.c;
        switch (b) {
            case 0:
                return new m93(w93Var, fy2Var, (byte) 0);
            default:
                return new m93(w93Var, fy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((m93) create(az2Var, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((m93) create(az2Var, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
