package defpackage;
public final class ia3 extends dob implements kx4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final oa3 d;
    public final int e;
    public Object f;

    public ia3(oa3 oa3Var, int i, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.d = oa3Var;
        this.e = i;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        int i = this.e;
        oa3 oa3Var = this.d;
        switch (b) {
            case 0:
                ia3 ia3Var = new ia3(oa3Var, i, uy2Var, (byte) 0);
                ia3Var.c = ((Boolean) obj).booleanValue();
                return ia3Var;
            default:
                ia3 ia3Var2 = new ia3(oa3Var, i, uy2Var, (byte) 1);
                ia3Var2.c = ((Boolean) obj).booleanValue();
                return ia3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
            case 0:
                return ((ia3) create(bool, uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((ia3) create(bool, uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
