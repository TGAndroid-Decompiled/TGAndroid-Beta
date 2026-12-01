package defpackage;
public final class k93 extends blb implements gu4 {
    public final byte a;
    public byte b;
    public final u93 c;

    public k93(u93 u93Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = u93Var;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                return new k93(u93Var, dy2Var, (byte) 0);
            default:
                return new k93(u93Var, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((k93) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
            default:
                return ((k93) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
