package defpackage;
public final class t93 extends blb implements gu4 {
    public hd9 a;
    public byte b;
    public Object c;
    public final hd9 d;
    public final u93 e;
    public final Object f;
    public final boolean h;

    public t93(hd9 hd9Var, u93 u93Var, Object obj, boolean z, dy2 dy2Var) {
        super(2, dy2Var);
        this.d = hd9Var;
        this.e = u93Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        t93 t93Var = new t93(this.d, this.e, this.f, this.h, dy2Var);
        t93Var.c = obj;
        return t93Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((t93) create((mf4) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
