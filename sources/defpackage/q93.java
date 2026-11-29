package defpackage;
public final class q93 extends yib implements kt4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final w93 d;
    public final int e;
    public Object f;

    public q93(w93 w93Var, int i, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.d = w93Var;
        this.e = i;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        int i = this.e;
        w93 w93Var = this.d;
        switch (b) {
            case 0:
                q93 q93Var = new q93(w93Var, i, fy2Var, (byte) 0);
                q93Var.c = ((Boolean) obj).booleanValue();
                return q93Var;
            default:
                q93 q93Var2 = new q93(w93Var, i, fy2Var, (byte) 1);
                q93Var2.c = ((Boolean) obj).booleanValue();
                return q93Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((q93) create(bool, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((q93) create(bool, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
