package defpackage;
public final class ra3 extends hob implements dv4 {
    public final byte a = 0;
    public byte b;
    public final va3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public ra3(jg9 jg9Var, va3 va3Var, hg9 hg9Var, dz2 dz2Var) {
        super(1, dz2Var);
        this.e = jg9Var;
        this.c = va3Var;
        this.f = hg9Var;
    }

    @Override
    public final dz2 create(dz2 dz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        va3 va3Var = this.c;
        switch (b) {
            case 0:
                return new ra3((jg9) obj2, va3Var, (hg9) obj, dz2Var);
            default:
                return new ra3(va3Var, (qz2) obj2, (rv4) obj, dz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        dz2 dz2Var = (dz2) obj;
        switch (b) {
            case 0:
                return ((ra3) create(dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((ra3) create(dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ra3(va3 va3Var, qz2 qz2Var, rv4 rv4Var, dz2 dz2Var) {
        super(1, dz2Var);
        this.c = va3Var;
        this.e = qz2Var;
        this.f = rv4Var;
    }
}
