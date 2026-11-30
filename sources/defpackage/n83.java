package defpackage;
public final class n83 extends oib implements ft4 {
    public final byte a;
    public byte b;
    public final x83 c;

    public n83(x83 x83Var, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = x83Var;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        x83 x83Var = this.c;
        switch (b) {
            case 0:
                return new n83(x83Var, ix2Var, (byte) 0);
            default:
                return new n83(x83Var, ix2Var, (byte) 1);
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
                return ((n83) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((n83) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
