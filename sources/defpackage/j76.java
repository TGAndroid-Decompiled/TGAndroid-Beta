package defpackage;
public final class j76 extends bu9 implements l05 {
    public a18 b;
    public lk2 c;
    public byte d;
    public Object e;
    public final n76 f;

    public j76(v03 v03Var, n76 n76Var) {
        super(2, v03Var);
        this.f = n76Var;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        j76 j76Var = new j76(v03Var, this.f);
        j76Var.e = obj;
        return j76Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((j76) create((gpa) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j76.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
