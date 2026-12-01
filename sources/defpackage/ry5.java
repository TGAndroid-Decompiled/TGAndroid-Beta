package defpackage;
public final class ry5 extends aj9 implements hu4 {
    public uq7 b;
    public ai2 c;
    public byte d;
    public Object e;
    public final vy5 f;

    public ry5(dy2 dy2Var, vy5 vy5Var) {
        super(2, dy2Var);
        this.f = vy5Var;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        ry5 ry5Var = new ry5(dy2Var, this.f);
        ry5Var.e = obj;
        return ry5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ry5) create((dda) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
