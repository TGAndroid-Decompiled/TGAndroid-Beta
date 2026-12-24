package defpackage;
public final class ua3 extends lsb implements ow4 {
    public final byte a;
    public byte b;
    public final eb3 c;

    public ua3(eb3 eb3Var, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = eb3Var;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        eb3 eb3Var = this.c;
        switch (b) {
            case 0:
                return new ua3(eb3Var, nz2Var, (byte) 0);
            default:
                return new ua3(eb3Var, nz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
            case 0:
                return ((ua3) create(i03Var, nz2Var)).invokeSuspend(emcVar);
            default:
                return ((ua3) create(i03Var, nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
