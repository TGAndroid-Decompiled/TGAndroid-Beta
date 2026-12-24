package defpackage;

import java.io.File;
public final class qa3 extends lsb implements ow4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public qa3(Object obj, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                qa3 qa3Var = new qa3((eb3) obj2, nz2Var, (byte) 0);
                qa3Var.c = obj;
                return qa3Var;
            default:
                qa3 qa3Var2 = new qa3((File) obj2, nz2Var, (byte) 1);
                qa3Var2.c = obj;
                return qa3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return ((qa3) create((kq4) obj, (nz2) obj2)).invokeSuspend(emcVar);
            default:
                return ((qa3) create((fz8) obj, (nz2) obj2)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
