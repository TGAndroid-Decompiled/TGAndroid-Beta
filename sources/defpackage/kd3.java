package defpackage;
public final class kd3 extends bzb implements a15 {
    public Throwable a;
    public byte b;
    public final rd3 c;

    public kd3(rd3 rd3Var, v13 v13Var) {
        super(1, v13Var);
        this.c = rd3Var;
    }

    @Override
    public final v13 create(v13 v13Var) {
        return new kd3(this.c, v13Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((kd3) create((v13) obj)).invokeSuspend(etc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
