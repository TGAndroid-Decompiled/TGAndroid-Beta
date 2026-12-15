package defpackage;
public final class fb3 extends dqb implements tv4 {
    public final byte a = 1;
    public byte b;
    public final jb3 c;
    public Object d;
    public final Object e;
    public final Object f;

    public fb3(ph9 ph9Var, jb3 jb3Var, nh9 nh9Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.e = ph9Var;
        this.c = jb3Var;
        this.f = nh9Var;
    }

    @Override
    public final qz2 create(qz2 qz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                return new fb3((ph9) obj2, jb3Var, (nh9) obj, qz2Var);
            default:
                return new fb3(jb3Var, (d03) obj2, (hw4) obj, qz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        qz2 qz2Var = (qz2) obj;
        switch (b) {
            case 0:
                return ((fb3) create(qz2Var)).invokeSuspend(ojcVar);
            default:
                return ((fb3) create(qz2Var)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public fb3(jb3 jb3Var, d03 d03Var, hw4 hw4Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.c = jb3Var;
        this.e = d03Var;
        this.f = hw4Var;
    }
}
