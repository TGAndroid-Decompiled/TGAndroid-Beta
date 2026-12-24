package defpackage;
public final class r86 extends sv9 implements q15 {
    public o28 b;
    public ol2 c;
    public byte d;
    public Object e;
    public final v86 f;

    public r86(x13 x13Var, v86 v86Var) {
        super(2, x13Var);
        this.f = v86Var;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        r86 r86Var = new r86(x13Var, this.f);
        r86Var.e = obj;
        return r86Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((r86) create((xqa) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r86.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
