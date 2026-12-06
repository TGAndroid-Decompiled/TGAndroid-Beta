package defpackage;
public final class oa3 extends pnb implements av4 {
    public final byte a = 0;
    public byte b;
    public final sa3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public oa3(of9 of9Var, sa3 sa3Var, mf9 mf9Var, bz2 bz2Var) {
        super(1, bz2Var);
        this.e = of9Var;
        this.c = sa3Var;
        this.f = mf9Var;
    }

    @Override
    public final bz2 create(bz2 bz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        sa3 sa3Var = this.c;
        switch (b) {
            case 0:
                return new oa3((of9) obj2, sa3Var, (mf9) obj, bz2Var);
            default:
                return new oa3(sa3Var, (oz2) obj2, (ov4) obj, bz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        bz2 bz2Var = (bz2) obj;
        switch (b) {
            case 0:
                return ((oa3) create(bz2Var)).invokeSuspend(chcVar);
            default:
                return ((oa3) create(bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public oa3(sa3 sa3Var, oz2 oz2Var, ov4 ov4Var, bz2 bz2Var) {
        super(1, bz2Var);
        this.c = sa3Var;
        this.e = oz2Var;
        this.f = ov4Var;
    }
}
