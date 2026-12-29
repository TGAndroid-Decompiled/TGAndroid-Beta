package defpackage;
public final class ao4 extends lqb implements lx4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public ao4(Object obj, Object obj2, wy2 wy2Var, byte b) {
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
                return new ao4((bo4) this.c, (ala) obj2, wy2Var, (byte) 0);
            case 1:
                return new ao4((fta) this.c, (oja) obj2, wy2Var, (byte) 1);
            default:
                return new ao4((zia) obj2, wy2Var);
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
                return ((ao4) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
            case 1:
                return ((ao4) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((ao4) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ao4(zia ziaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.d = ziaVar;
    }
}
