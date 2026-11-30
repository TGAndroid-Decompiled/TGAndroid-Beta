package defpackage;
public final class t83 extends oib implements rs4 {
    public final byte a = 1;
    public byte b;
    public final x83 c;
    public Object d;
    public final Object e;
    public final Object f;

    public t83(xa9 xa9Var, x83 x83Var, va9 va9Var, ix2 ix2Var) {
        super(1, ix2Var);
        this.e = xa9Var;
        this.c = x83Var;
        this.f = va9Var;
    }

    @Override
    public final ix2 create(ix2 ix2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        x83 x83Var = this.c;
        switch (b) {
            case 0:
                return new t83((xa9) obj2, x83Var, (va9) obj, ix2Var);
            default:
                return new t83(x83Var, (vx2) obj2, (ft4) obj, ix2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        ix2 ix2Var = (ix2) obj;
        switch (b) {
            case 0:
                return ((t83) create(ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((t83) create(ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t83.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public t83(x83 x83Var, vx2 vx2Var, ft4 ft4Var, ix2 ix2Var) {
        super(1, ix2Var);
        this.c = x83Var;
        this.e = vx2Var;
        this.f = ft4Var;
    }
}
