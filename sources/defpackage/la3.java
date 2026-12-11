package defpackage;
public final class la3 extends hob implements rv4 {
    public final byte a;
    public byte b;
    public final va3 c;

    public la3(va3 va3Var, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = va3Var;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        va3 va3Var = this.c;
        switch (b) {
            case 0:
                return new la3(va3Var, dz2Var, (byte) 0);
            default:
                return new la3(va3Var, dz2Var, (byte) 1);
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
                return ((la3) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((la3) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
