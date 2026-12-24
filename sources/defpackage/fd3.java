package defpackage;

import java.io.File;
public final class fd3 extends i0c implements q15 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public fd3(Object obj, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                fd3 fd3Var = new fd3((td3) obj2, x13Var, (byte) 0);
                fd3Var.c = obj;
                return fd3Var;
            default:
                fd3 fd3Var2 = new fd3((File) obj2, x13Var, (byte) 1);
                fd3Var2.c = obj;
                return fd3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((fd3) create((jv4) obj, (x13) obj2)).invokeSuspend(nucVar);
            default:
                return ((fd3) create((x59) obj, (x13) obj2)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
