package defpackage;

import java.io.File;
public final class m83 extends vjb implements kt4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public m83(Object obj, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                m83 m83Var = new m83((a93) obj2, kx2Var, (byte) 0);
                m83Var.c = obj;
                return m83Var;
            default:
                m83 m83Var2 = new m83((File) obj2, kx2Var, (byte) 1);
                m83Var2.c = obj;
                return m83Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((m83) create((pn4) obj, (kx2) obj2)).invokeSuspend(edcVar);
            default:
                return ((m83) create((hs8) obj, (kx2) obj2)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
