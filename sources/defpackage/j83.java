package defpackage;

import java.io.File;
public final class j83 extends oib implements ft4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public j83(Object obj, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                j83 j83Var = new j83((x83) obj2, ix2Var, (byte) 0);
                j83Var.c = obj;
                return j83Var;
            default:
                j83 j83Var2 = new j83((File) obj2, ix2Var, (byte) 1);
                j83Var2.c = obj;
                return j83Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return ((j83) create((kn4) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            default:
                return ((j83) create((yq8) obj, (ix2) obj2)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
