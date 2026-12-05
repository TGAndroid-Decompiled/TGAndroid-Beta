package defpackage;
public final class im4 extends hnb implements jv4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public im4(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new im4((jm4) this.c, (tha) obj2, wy2Var, (byte) 0);
            case 1:
                return new im4((uqa) this.c, (iga) obj2, wy2Var, (byte) 1);
            default:
                return new im4((s6d) obj2, wy2Var);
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
                return ((im4) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
            case 1:
                return ((im4) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((im4) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public im4(s6d s6dVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.d = s6dVar;
    }
}
