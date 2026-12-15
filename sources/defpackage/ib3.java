package defpackage;
public final class ib3 extends dqb implements hw4 {
    public nh9 a;
    public byte b;
    public Object c;
    public final nh9 d;
    public final jb3 e;
    public final Object f;
    public final boolean h;

    public ib3(nh9 nh9Var, jb3 jb3Var, Object obj, boolean z, qz2 qz2Var) {
        super(2, qz2Var);
        this.d = nh9Var;
        this.e = jb3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        ib3 ib3Var = new ib3(this.d, this.e, this.f, this.h, qz2Var);
        ib3Var.c = obj;
        return ib3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ib3) create((qh4) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
