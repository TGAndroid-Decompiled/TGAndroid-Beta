package defpackage;
public final class da3 extends hnb implements jv4 {
    public final byte a;
    public byte b;
    public final na3 c;

    public da3(na3 na3Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = na3Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                return new da3(na3Var, wy2Var, (byte) 0);
            default:
                return new da3(na3Var, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((da3) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((da3) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
