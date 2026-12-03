package defpackage;
public final class ia3 extends ulb implements bv4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final oa3 d;
    public final int e;
    public Object f;

    public ia3(oa3 oa3Var, int i, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.d = oa3Var;
        this.e = i;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        int i = this.e;
        oa3 oa3Var = this.d;
        switch (b) {
            case 0:
                ia3 ia3Var = new ia3(oa3Var, i, xy2Var, (byte) 0);
                ia3Var.c = ((Boolean) obj).booleanValue();
                return ia3Var;
            default:
                ia3 ia3Var2 = new ia3(oa3Var, i, xy2Var, (byte) 1);
                ia3Var2.c = ((Boolean) obj).booleanValue();
                return ia3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
            case 0:
                return ((ia3) create(bool, xy2Var)).invokeSuspend(gfcVar);
            default:
                return ((ia3) create(bool, xy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
