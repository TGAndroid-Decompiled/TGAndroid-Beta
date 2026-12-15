package defpackage;

import java.io.File;
public final class va3 extends spb implements ew4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public va3(Object obj, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                va3 va3Var = new va3((jb3) obj2, qz2Var, (byte) 0);
                va3Var.c = obj;
                return va3Var;
            default:
                va3 va3Var2 = new va3((File) obj2, qz2Var, (byte) 1);
                va3Var2.c = obj;
                return va3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        switch (b) {
            case 0:
                return ((va3) create((iq4) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            default:
                return ((va3) create((kx8) obj, (qz2) obj2)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
