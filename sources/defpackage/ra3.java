package defpackage;
public final class ra3 extends pnb implements ov4 {
    public mf9 a;
    public byte b;
    public Object c;
    public final mf9 d;
    public final sa3 e;
    public final Object f;
    public final boolean h;

    public ra3(mf9 mf9Var, sa3 sa3Var, Object obj, boolean z, bz2 bz2Var) {
        super(2, bz2Var);
        this.d = mf9Var;
        this.e = sa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        ra3 ra3Var = new ra3(this.d, this.e, this.f, this.h, bz2Var);
        ra3Var.c = obj;
        return ra3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ra3) create((wg4) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
