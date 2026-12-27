package defpackage;
public final class ur4 extends b0c implements k15 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public ur4(Object obj, Object obj2, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ur4((vr4) this.c, (pta) obj2, p13Var, (byte) 0);
            case 1:
                return new ur4((k2b) this.c, (csa) obj2, p13Var, (byte) 1);
            default:
                return new ur4((ira) obj2, p13Var);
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
                return ((ur4) create(k23Var, p13Var)).invokeSuspend(rdeVar);
            case 1:
                return ((ur4) create(k23Var, p13Var)).invokeSuspend(rdeVar);
            default:
                return ((ur4) create(k23Var, p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public ur4(ira iraVar, p13 p13Var) {
        super(2, p13Var);
        this.a = (byte) 2;
        this.d = iraVar;
    }
}
