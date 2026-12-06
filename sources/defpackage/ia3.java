package defpackage;
public final class ia3 extends pnb implements ov4 {
    public final byte a;
    public byte b;
    public final sa3 c;

    public ia3(sa3 sa3Var, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = sa3Var;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        sa3 sa3Var = this.c;
        switch (b) {
            case 0:
                return new ia3(sa3Var, bz2Var, (byte) 0);
            default:
                return new ia3(sa3Var, bz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
            case 0:
                return ((ia3) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
            default:
                return ((ia3) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
