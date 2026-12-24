package defpackage;
public final class db3 extends lsb implements ow4 {
    public kj9 a;
    public byte b;
    public Object c;
    public final kj9 d;
    public final eb3 e;
    public final Object f;
    public final boolean h;

    public db3(kj9 kj9Var, eb3 eb3Var, Object obj, boolean z, nz2 nz2Var) {
        super(2, nz2Var);
        this.d = kj9Var;
        this.e = eb3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        db3 db3Var = new db3(this.d, this.e, this.f, this.h, nz2Var);
        db3Var.c = obj;
        return db3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((db3) create((nh4) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
