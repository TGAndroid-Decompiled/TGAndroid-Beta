package defpackage;
public final class cn4 extends spb implements ew4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public cn4(Object obj, Object obj2, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new cn4((dn4) this.c, (cka) obj2, qz2Var, (byte) 0);
            case 1:
                return new cn4((fta) this.c, (qia) obj2, qz2Var, (byte) 1);
            default:
                return new cn4((wha) obj2, qz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((cn4) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
            case 1:
                return ((cn4) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
            default:
                return ((cn4) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public cn4(wha whaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.d = whaVar;
    }
}
