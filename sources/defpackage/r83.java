package defpackage;
public final class r83 extends oib implements ft4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final x83 d;
    public final int e;
    public Object f;

    public r83(x83 x83Var, int i, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.d = x83Var;
        this.e = i;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        int i = this.e;
        x83 x83Var = this.d;
        switch (b) {
            case 0:
                r83 r83Var = new r83(x83Var, i, ix2Var, (byte) 0);
                r83Var.c = ((Boolean) obj).booleanValue();
                return r83Var;
            default:
                r83 r83Var2 = new r83(x83Var, i, ix2Var, (byte) 1);
                r83Var2.c = ((Boolean) obj).booleanValue();
                return r83Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
            case 0:
                return ((r83) create(bool, ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((r83) create(bool, ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
