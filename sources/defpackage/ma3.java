package defpackage;
public final class ma3 extends pnb implements ov4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final sa3 d;
    public final int e;
    public Object f;

    public ma3(sa3 sa3Var, int i, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.d = sa3Var;
        this.e = i;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        int i = this.e;
        sa3 sa3Var = this.d;
        switch (b) {
            case 0:
                ma3 ma3Var = new ma3(sa3Var, i, bz2Var, (byte) 0);
                ma3Var.c = ((Boolean) obj).booleanValue();
                return ma3Var;
            default:
                ma3 ma3Var2 = new ma3(sa3Var, i, bz2Var, (byte) 1);
                ma3Var2.c = ((Boolean) obj).booleanValue();
                return ma3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
            case 0:
                return ((ma3) create(bool, bz2Var)).invokeSuspend(chcVar);
            default:
                return ((ma3) create(bool, bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
