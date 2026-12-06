package defpackage;
public final class b06 extends hl9 implements ov4 {
    public ft7 b;
    public si2 c;
    public byte d;
    public Object e;
    public final f06 f;

    public b06(bz2 bz2Var, f06 f06Var) {
        super(2, bz2Var);
        this.f = f06Var;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        b06 b06Var = new b06(bz2Var, this.f);
        b06Var.e = obj;
        return b06Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((b06) create((lfa) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b06.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
