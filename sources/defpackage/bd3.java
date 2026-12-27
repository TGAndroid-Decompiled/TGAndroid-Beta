package defpackage;
public final class bd3 extends b0c implements k15 {
    public final byte a;
    public byte b;
    public final ld3 c;

    public bd3(ld3 ld3Var, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = ld3Var;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        ld3 ld3Var = this.c;
        switch (b) {
            case 0:
                return new bd3(ld3Var, p13Var, (byte) 0);
            default:
                return new bd3(ld3Var, p13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
            case 0:
                return ((bd3) create(k23Var, p13Var)).invokeSuspend(rdeVar);
            default:
                return ((bd3) create(k23Var, p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
