package defpackage;
public final class q93 extends alb implements tt4 {
    public final byte a = 0;
    public byte b;
    public final u93 c;
    public Object d;
    public final Object e;
    public final Object f;

    public q93(id9 id9Var, u93 u93Var, gd9 gd9Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.e = id9Var;
        this.c = u93Var;
        this.f = gd9Var;
    }

    @Override
    public final dy2 create(dy2 dy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                return new q93((id9) obj2, u93Var, (gd9) obj, dy2Var);
            default:
                return new q93(u93Var, (qy2) obj2, (hu4) obj, dy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        dy2 dy2Var = (dy2) obj;
        switch (b) {
            case 0:
                return ((q93) create(dy2Var)).invokeSuspend(jecVar);
            default:
                return ((q93) create(dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q93.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public q93(u93 u93Var, qy2 qy2Var, hu4 hu4Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.c = u93Var;
        this.e = qy2Var;
        this.f = hu4Var;
    }
}
