package defpackage;

import java.io.File;
public final class dd3 extends bzb implements o15 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public dd3(Object obj, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                dd3 dd3Var = new dd3((rd3) obj2, v13Var, (byte) 0);
                dd3Var.c = obj;
                return dd3Var;
            default:
                dd3 dd3Var2 = new dd3((File) obj2, v13Var, (byte) 1);
                dd3Var2.c = obj;
                return dd3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                return ((dd3) create((hv4) obj, (v13) obj2)).invokeSuspend(etcVar);
            default:
                return ((dd3) create((y49) obj, (v13) obj2)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
