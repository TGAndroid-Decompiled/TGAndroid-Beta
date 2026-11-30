package defpackage;
public final class sx5 extends wh9 implements kt4 {
    public sp7 b;
    public hh2 c;
    public byte d;
    public Object e;
    public final wx5 f;

    public sx5(kx2 kx2Var, wx5 wx5Var) {
        super(2, kx2Var);
        this.f = wx5Var;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        sx5 sx5Var = new sx5(kx2Var, this.f);
        sx5Var.e = obj;
        return sx5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((sx5) create((zba) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
