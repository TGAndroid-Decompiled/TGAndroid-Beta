package defpackage;
public final class fb3 extends spb implements qv4 {
    public final byte a = 1;
    public byte b;
    public final jb3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public fb3(lh9 lh9Var, jb3 jb3Var, jh9 jh9Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.e = lh9Var;
        this.c = jb3Var;
        this.f = jh9Var;
    }

    @Override
    public final qz2 create(qz2 qz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                return new fb3((lh9) obj2, jb3Var, (jh9) obj, qz2Var);
            default:
                return new fb3(jb3Var, (d03) obj2, (ew4) obj, qz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        qz2 qz2Var = (qz2) obj;
        switch (b) {
            case 0:
                return ((fb3) create(qz2Var)).invokeSuspend(fjcVar);
            default:
                return ((fb3) create(qz2Var)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public fb3(jb3 jb3Var, d03 d03Var, ew4 ew4Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.c = jb3Var;
        this.e = d03Var;
        this.f = ew4Var;
    }
}
