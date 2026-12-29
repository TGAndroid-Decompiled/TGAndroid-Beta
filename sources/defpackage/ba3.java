package defpackage;

import java.io.File;
public final class ba3 extends lqb implements lx4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public ba3(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ba3 ba3Var = new ba3((pa3) obj2, wy2Var, (byte) 0);
                ba3Var.c = obj;
                return ba3Var;
            default:
                ba3 ba3Var2 = new ba3((File) obj2, wy2Var, (byte) 1);
                ba3Var2.c = obj;
                return ba3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((ba3) create((gr4) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            default:
                return ((ba3) create((vy8) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
