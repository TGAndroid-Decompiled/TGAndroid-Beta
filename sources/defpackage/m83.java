package defpackage;

import java.io.File;
public final class m83 extends ajb implements vu4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public m83(Object obj, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                m83 m83Var = new m83((a93) obj2, hx2Var, (byte) 0);
                m83Var.c = obj;
                return m83Var;
            default:
                m83 m83Var2 = new m83((File) obj2, hx2Var, (byte) 1);
                m83Var2.c = obj;
                return m83Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                return ((m83) create((uo4) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            default:
                return ((m83) create((vt8) obj, (hx2) obj2)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
