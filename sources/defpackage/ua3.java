package defpackage;
public final class ua3 extends hob implements rv4 {
    public hg9 a;
    public byte b;
    public Object c;
    public final hg9 d;
    public final va3 e;
    public final Object f;
    public final boolean h;

    public ua3(hg9 hg9Var, va3 va3Var, Object obj, boolean z, dz2 dz2Var) {
        super(2, dz2Var);
        this.d = hg9Var;
        this.e = va3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        ua3 ua3Var = new ua3(this.d, this.e, this.f, this.h, dz2Var);
        ua3Var.c = obj;
        return ua3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((ua3) create((zg4) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
