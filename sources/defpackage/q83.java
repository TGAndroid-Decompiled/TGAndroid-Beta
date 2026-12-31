package defpackage;
public final class q83 extends ajb implements vu4 {
    public final byte a;
    public byte b;
    public final a93 c;

    public q83(a93 a93Var, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = a93Var;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                return new q83(a93Var, hx2Var, (byte) 0);
            default:
                return new q83(a93Var, hx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
            case 0:
                return ((q83) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((q83) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
