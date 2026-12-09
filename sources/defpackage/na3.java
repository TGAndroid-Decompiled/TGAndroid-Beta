package defpackage;
public final class na3 extends lob implements tv4 {
    public final byte a;
    public byte b;
    public final xa3 c;

    public na3(xa3 xa3Var, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = xa3Var;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        xa3 xa3Var = this.c;
        switch (b) {
            case 0:
                return new na3(xa3Var, gz2Var, (byte) 0);
            default:
                return new na3(xa3Var, gz2Var, (byte) 1);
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
                return ((na3) create(b03Var, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((na3) create(b03Var, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
