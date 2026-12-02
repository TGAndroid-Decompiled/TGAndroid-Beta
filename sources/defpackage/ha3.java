package defpackage;
public final class ha3 extends ulb implements av4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final na3 d;
    public final int e;
    public Object f;

    public ha3(na3 na3Var, int i, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = na3Var;
        this.e = i;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        int i = this.e;
        na3 na3Var = this.d;
        switch (b) {
            case 0:
                ha3 ha3Var = new ha3(na3Var, i, wy2Var, (byte) 0);
                ha3Var.c = ((Boolean) obj).booleanValue();
                return ha3Var;
            default:
                ha3 ha3Var2 = new ha3(na3Var, i, wy2Var, (byte) 1);
                ha3Var2.c = ((Boolean) obj).booleanValue();
                return ha3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((ha3) create(bool, wy2Var)).invokeSuspend(gfcVar);
            default:
                return ((ha3) create(bool, wy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
