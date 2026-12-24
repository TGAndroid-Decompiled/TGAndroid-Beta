package defpackage;
public final class ds4 extends i0c implements q15 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public ds4(Object obj, Object obj2, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ds4((es4) this.c, (wta) obj2, x13Var, (byte) 0);
            case 1:
                return new ds4((s2b) this.c, (ksa) obj2, x13Var, (byte) 1);
            default:
                return new ds4((omd) obj2, x13Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((ds4) create(s23Var, x13Var)).invokeSuspend(nucVar);
            case 1:
                return ((ds4) create(s23Var, x13Var)).invokeSuspend(nucVar);
            default:
                return ((ds4) create(s23Var, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ds4(omd omdVar, x13 x13Var) {
        super(2, x13Var);
        this.a = (byte) 2;
        this.d = omdVar;
    }
}
