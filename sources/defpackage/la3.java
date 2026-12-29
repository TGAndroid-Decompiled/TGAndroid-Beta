package defpackage;
public final class la3 extends lqb implements xw4 {
    public final byte a = 0;
    public byte b;
    public final pa3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public la3(mi9 mi9Var, pa3 pa3Var, ki9 ki9Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.e = mi9Var;
        this.c = pa3Var;
        this.f = ki9Var;
    }

    @Override
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        pa3 pa3Var = this.c;
        switch (b) {
            case 0:
                return new la3((mi9) obj2, pa3Var, (ki9) obj, wy2Var);
            default:
                return new la3(pa3Var, (jz2) obj2, (lx4) obj, wy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
            case 0:
                return ((la3) create(wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((la3) create(wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public la3(pa3 pa3Var, jz2 jz2Var, lx4 lx4Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = pa3Var;
        this.e = jz2Var;
        this.f = lx4Var;
    }
}
