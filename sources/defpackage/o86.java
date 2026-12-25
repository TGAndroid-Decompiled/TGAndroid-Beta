package defpackage;
public final class o86 extends su9 implements o15 {
    public b28 b;
    public ml2 c;
    public byte d;
    public Object e;
    public final s86 f;

    public o86(v13 v13Var, s86 s86Var) {
        super(2, v13Var);
        this.f = s86Var;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        o86 o86Var = new o86(v13Var, this.f);
        o86Var.e = obj;
        return o86Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((o86) create((xpa) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o86.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
