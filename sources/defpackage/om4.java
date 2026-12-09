package defpackage;
public final class om4 extends lob implements tv4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public om4(Object obj, Object obj2, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new om4((pm4) this.c, (zia) obj2, gz2Var, (byte) 0);
            case 1:
                return new om4((dsa) this.c, (oha) obj2, gz2Var, (byte) 1);
            default:
                return new om4((uga) obj2, gz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
            case 0:
                return ((om4) create(b03Var, gz2Var)).invokeSuspend(whcVar);
            case 1:
                return ((om4) create(b03Var, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((om4) create(b03Var, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public om4(uga ugaVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.a = (byte) 2;
        this.d = ugaVar;
    }
}
