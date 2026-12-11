package defpackage;
public final class om4 extends hob implements rv4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public om4(Object obj, Object obj2, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new om4((pm4) this.c, (sia) obj2, dz2Var, (byte) 0);
            case 1:
                return new om4((wra) this.c, (gha) obj2, dz2Var, (byte) 1);
            default:
                return new om4((mga) obj2, dz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
            case 0:
                return ((om4) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
            case 1:
                return ((om4) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((om4) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public om4(mga mgaVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.a = (byte) 2;
        this.d = mgaVar;
    }
}
