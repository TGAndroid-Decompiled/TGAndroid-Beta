package defpackage;
public final class j86 extends nv9 implements k15 {
    public j28 b;
    public fl2 c;
    public byte d;
    public Object e;
    public final n86 f;

    public j86(p13 p13Var, n86 n86Var) {
        super(2, p13Var);
        this.f = n86Var;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        j86 j86Var = new j86(p13Var, this.f);
        j86Var.e = obj;
        return j86Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((j86) create((pqa) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j86.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
