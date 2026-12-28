package defpackage;
public final class ea3 extends dob implements kx4 {
    public final byte a;
    public byte b;
    public final oa3 c;

    public ea3(oa3 oa3Var, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = oa3Var;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                return new ea3(oa3Var, uy2Var, (byte) 0);
            default:
                return new ea3(oa3Var, uy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
            case 0:
                return ((ea3) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((ea3) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
