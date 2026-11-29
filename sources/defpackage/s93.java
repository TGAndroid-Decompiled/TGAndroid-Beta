package defpackage;
public final class s93 extends yib implements ws4 {
    public final byte a = 0;
    public byte b;
    public final w93 c;
    public Object d;
    public final Object e;
    public final Object f;

    public s93(hb9 hb9Var, w93 w93Var, fb9 fb9Var, fy2 fy2Var) {
        super(1, fy2Var);
        this.e = hb9Var;
        this.c = w93Var;
        this.f = fb9Var;
    }

    @Override
    public final fy2 create(fy2 fy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        w93 w93Var = this.c;
        switch (b) {
            case 0:
                return new s93((hb9) obj2, w93Var, (fb9) obj, fy2Var);
            default:
                return new s93(w93Var, (sy2) obj2, (kt4) obj, fy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        fy2 fy2Var = (fy2) obj;
        switch (b) {
            case 0:
                return ((s93) create(fy2Var)).invokeSuspend(iccVar);
            default:
                return ((s93) create(fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s93.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public s93(w93 w93Var, sy2 sy2Var, kt4 kt4Var, fy2 fy2Var) {
        super(1, fy2Var);
        this.c = w93Var;
        this.e = sy2Var;
        this.f = kt4Var;
    }
}
