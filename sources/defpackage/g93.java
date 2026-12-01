package defpackage;

import java.io.File;
public final class g93 extends alb implements hu4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public g93(Object obj, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                g93 g93Var = new g93((u93) obj2, dy2Var, (byte) 0);
                g93Var.c = obj;
                return g93Var;
            default:
                g93 g93Var2 = new g93((File) obj2, dy2Var, (byte) 1);
                g93Var2.c = obj;
                return g93Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        switch (b) {
            case 0:
                return ((g93) create((no4) obj, (dy2) obj2)).invokeSuspend(jecVar);
            default:
                return ((g93) create((kt8) obj, (dy2) obj2)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
