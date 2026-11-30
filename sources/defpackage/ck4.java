package defpackage;
public final class ck4 extends oib implements ft4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public ck4(Object obj, Object obj2, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ck4((dk4) this.c, (mda) obj2, ix2Var, (byte) 0);
            case 1:
                return new ck4((kma) this.c, (bca) obj2, ix2Var, (byte) 1);
            default:
                return new ck4((i1d) obj2, ix2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
            case 0:
                return ((ck4) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
            case 1:
                return ((ck4) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((ck4) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ck4(i1d i1dVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.a = (byte) 2;
        this.d = i1dVar;
    }
}
