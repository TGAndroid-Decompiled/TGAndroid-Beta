package defpackage;
public final class pa3 extends hob implements rv4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final va3 d;
    public final int e;
    public Object f;

    public pa3(va3 va3Var, int i, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.d = va3Var;
        this.e = i;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        int i = this.e;
        va3 va3Var = this.d;
        switch (b) {
            case 0:
                pa3 pa3Var = new pa3(va3Var, i, dz2Var, (byte) 0);
                pa3Var.c = ((Boolean) obj).booleanValue();
                return pa3Var;
            default:
                pa3 pa3Var2 = new pa3(va3Var, i, dz2Var, (byte) 1);
                pa3Var2.c = ((Boolean) obj).booleanValue();
                return pa3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
            case 0:
                return ((pa3) create(bool, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((pa3) create(bool, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
