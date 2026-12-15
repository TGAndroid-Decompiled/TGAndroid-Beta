package defpackage;
public final class fn4 extends dqb implements hw4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public fn4(Object obj, Object obj2, qz2 qz2Var, byte b) {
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
                return new fn4((gn4) this.c, (gka) obj2, qz2Var, (byte) 0);
            case 1:
                return new fn4((jta) this.c, (uia) obj2, qz2Var, (byte) 1);
            default:
                return new fn4((aia) obj2, qz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((fn4) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
            case 1:
                return ((fn4) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
            default:
                return ((fn4) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public fn4(aia aiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.d = aiaVar;
    }
}
