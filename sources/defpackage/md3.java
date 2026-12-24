package defpackage;
public final class md3 extends i0c implements c15 {
    public Throwable a;
    public byte b;
    public final td3 c;

    public md3(td3 td3Var, x13 x13Var) {
        super(1, x13Var);
        this.c = td3Var;
    }

    @Override
    public final x13 create(x13 x13Var) {
        return new md3(this.c, x13Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((md3) create((x13) obj)).invokeSuspend(nuc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
