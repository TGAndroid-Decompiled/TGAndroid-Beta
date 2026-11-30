package defpackage;
public final class ik4 extends vjb implements kt4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public ik4(Object obj, Object obj2, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ik4((jk4) this.c, (sea) obj2, kx2Var, (byte) 0);
            case 1:
                return new ik4((rna) this.c, (hda) obj2, kx2Var, (byte) 1);
            default:
                return new ik4((a3d) obj2, kx2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((ik4) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
            case 1:
                return ((ik4) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((ik4) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ik4(a3d a3dVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.a = (byte) 2;
        this.d = a3dVar;
    }
}
