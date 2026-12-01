package defpackage;
public final class qy5 extends aj9 implements gu4 {
    public vq7 b;
    public ai2 c;
    public byte d;
    public Object e;
    public final uy5 f;

    public qy5(dy2 dy2Var, uy5 uy5Var) {
        super(2, dy2Var);
        this.f = uy5Var;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        qy5 qy5Var = new qy5(dy2Var, this.f);
        qy5Var.e = obj;
        return qy5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((qy5) create((eda) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
