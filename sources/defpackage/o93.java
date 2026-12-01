package defpackage;
public final class o93 extends alb implements hu4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final u93 d;
    public final int e;
    public Object f;

    public o93(u93 u93Var, int i, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = u93Var;
        this.e = i;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        int i = this.e;
        u93 u93Var = this.d;
        switch (b) {
            case 0:
                o93 o93Var = new o93(u93Var, i, dy2Var, (byte) 0);
                o93Var.c = ((Boolean) obj).booleanValue();
                return o93Var;
            default:
                o93 o93Var2 = new o93(u93Var, i, dy2Var, (byte) 1);
                o93Var2.c = ((Boolean) obj).booleanValue();
                return o93Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((o93) create(bool, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((o93) create(bool, dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
