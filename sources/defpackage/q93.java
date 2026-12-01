package defpackage;
public final class q93 extends blb implements st4 {
    public final byte a = 0;
    public byte b;
    public final u93 c;
    public Object d;
    public final Object e;
    public final Object f;

    public q93(jd9 jd9Var, u93 u93Var, hd9 hd9Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.e = jd9Var;
        this.c = u93Var;
        this.f = hd9Var;
    }

    @Override
    public final dy2 create(dy2 dy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                return new q93((jd9) obj2, u93Var, (hd9) obj, dy2Var);
            default:
                return new q93(u93Var, (qy2) obj2, (gu4) obj, dy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        lec lecVar = lec.a;
        dy2 dy2Var = (dy2) obj;
        switch (b) {
            case 0:
                return ((q93) create(dy2Var)).invokeSuspend(lecVar);
            default:
                return ((q93) create(dy2Var)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q93.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public q93(u93 u93Var, qy2 qy2Var, gu4 gu4Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.c = u93Var;
        this.e = qy2Var;
        this.f = gu4Var;
    }
}
