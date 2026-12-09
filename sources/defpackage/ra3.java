package defpackage;
public final class ra3 extends lob implements tv4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final xa3 d;
    public final int e;
    public Object f;

    public ra3(xa3 xa3Var, int i, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.d = xa3Var;
        this.e = i;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        int i = this.e;
        xa3 xa3Var = this.d;
        switch (b) {
            case 0:
                ra3 ra3Var = new ra3(xa3Var, i, gz2Var, (byte) 0);
                ra3Var.c = ((Boolean) obj).booleanValue();
                return ra3Var;
            default:
                ra3 ra3Var2 = new ra3(xa3Var, i, gz2Var, (byte) 1);
                ra3Var2.c = ((Boolean) obj).booleanValue();
                return ra3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
            case 0:
                return ((ra3) create(bool, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((ra3) create(bool, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
