package defpackage;
public final class fa3 extends lqb implements lx4 {
    public final byte a;
    public byte b;
    public final pa3 c;

    public fa3(pa3 pa3Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = pa3Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        pa3 pa3Var = this.c;
        switch (b) {
            case 0:
                return new fa3(pa3Var, wy2Var, (byte) 0);
            default:
                return new fa3(pa3Var, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((fa3) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((fa3) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
