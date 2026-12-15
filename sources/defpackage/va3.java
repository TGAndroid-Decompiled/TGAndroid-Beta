package defpackage;

import java.io.File;
public final class va3 extends dqb implements hw4 {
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
        ojc ojcVar = ojc.a;
        switch (b) {
            case 0:
                return ((va3) create((lq4) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            default:
                return ((va3) create((ox8) obj, (qz2) obj2)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
