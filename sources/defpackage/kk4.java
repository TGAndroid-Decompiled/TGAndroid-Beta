package defpackage;
public final class kk4 extends yib implements kt4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public kk4(Object obj, Object obj2, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new kk4((lk4) this.c, (sda) obj2, fy2Var, (byte) 0);
            case 1:
                return new kk4((tma) this.c, (hca) obj2, fy2Var, (byte) 1);
            default:
                return new kk4((t1d) obj2, fy2Var);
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
                return ((kk4) create(az2Var, fy2Var)).invokeSuspend(iccVar);
            case 1:
                return ((kk4) create(az2Var, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((kk4) create(az2Var, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public kk4(t1d t1dVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.a = (byte) 2;
        this.d = t1dVar;
    }
}
