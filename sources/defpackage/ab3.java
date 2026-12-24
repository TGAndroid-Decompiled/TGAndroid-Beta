package defpackage;
public final class ab3 extends lsb implements aw4 {
    public final byte a = 1;
    public byte b;
    public final eb3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public ab3(mj9 mj9Var, eb3 eb3Var, kj9 kj9Var, nz2 nz2Var) {
        super(1, nz2Var);
        this.e = mj9Var;
        this.c = eb3Var;
        this.f = kj9Var;
    }

    @Override
    public final nz2 create(nz2 nz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        eb3 eb3Var = this.c;
        switch (b) {
            case 0:
                return new ab3((mj9) obj2, eb3Var, (kj9) obj, nz2Var);
            default:
                return new ab3(eb3Var, (a03) obj2, (ow4) obj, nz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        nz2 nz2Var = (nz2) obj;
        switch (b) {
            case 0:
                return ((ab3) create(nz2Var)).invokeSuspend(emcVar);
            default:
                return ((ab3) create(nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ab3(eb3 eb3Var, a03 a03Var, ow4 ow4Var, nz2 nz2Var) {
        super(1, nz2Var);
        this.c = eb3Var;
        this.e = a03Var;
        this.f = ow4Var;
    }
}
