package defpackage;
public final class ea3 extends ulb implements bv4 {
    public final byte a;
    public byte b;
    public final oa3 c;

    public ea3(oa3 oa3Var, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = oa3Var;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                return new ea3(oa3Var, xy2Var, (byte) 0);
            default:
                return new ea3(oa3Var, xy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
            case 0:
                return ((ea3) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
            default:
                return ((ea3) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
