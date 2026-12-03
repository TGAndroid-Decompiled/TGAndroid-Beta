package defpackage;
public final class ka3 extends ulb implements nu4 {
    public final byte a = 1;
    public byte b;
    public final oa3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public ka3(zd9 zd9Var, oa3 oa3Var, xd9 xd9Var, xy2 xy2Var) {
        super(1, xy2Var);
        this.e = zd9Var;
        this.c = oa3Var;
        this.f = xd9Var;
    }

    @Override
    public final xy2 create(xy2 xy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                return new ka3((zd9) obj2, oa3Var, (xd9) obj, xy2Var);
            default:
                return new ka3(oa3Var, (kz2) obj2, (bv4) obj, xy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        xy2 xy2Var = (xy2) obj;
        switch (b) {
            case 0:
                return ((ka3) create(xy2Var)).invokeSuspend(gfcVar);
            default:
                return ((ka3) create(xy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ka3(oa3 oa3Var, kz2 kz2Var, bv4 bv4Var, xy2 xy2Var) {
        super(1, xy2Var);
        this.c = oa3Var;
        this.e = kz2Var;
        this.f = bv4Var;
    }
}
