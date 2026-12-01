package defpackage;
public final class el4 extends alb implements hu4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public el4(Object obj, Object obj2, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new el4((fl4) this.c, (wfa) obj2, dy2Var, (byte) 0);
            case 1:
                return new el4((xoa) this.c, (lea) obj2, dy2Var, (byte) 1);
            default:
                return new el4((d4d) obj2, dy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((el4) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
            case 1:
                return ((el4) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((el4) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public el4(d4d d4dVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.a = (byte) 2;
        this.d = d4dVar;
    }
}
