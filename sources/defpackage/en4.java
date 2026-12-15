package defpackage;
public final class en4 extends zpb implements gw4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public en4(Object obj, Object obj2, qz2 qz2Var, byte b) {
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
                return new en4((fn4) this.c, (fka) obj2, qz2Var, (byte) 0);
            case 1:
                return new en4((ita) this.c, (tia) obj2, qz2Var, (byte) 1);
            default:
                return new en4((zha) obj2, qz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((en4) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
            case 1:
                return ((en4) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
            default:
                return ((en4) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public en4(zha zhaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.d = zhaVar;
    }
}
