package defpackage;

import java.io.File;
public final class bc3 extends gyb implements l05 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public bc3(Object obj, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                bc3 bc3Var = new bc3((pc3) obj2, v03Var, (byte) 0);
                bc3Var.c = obj;
                return bc3Var;
            default:
                bc3 bc3Var2 = new bc3((File) obj2, v03Var, (byte) 1);
                bc3Var2.c = obj;
                return bc3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return ((bc3) create((eu4) obj, (v03) obj2)).invokeSuspend(fscVar);
            default:
                return ((bc3) create((i49) obj, (v03) obj2)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
