package defpackage;
public final class fd3 extends b0c implements k15 {
    public final byte a;
    public byte b;
    public boolean c;
    public final ld3 d;
    public final int e;
    public Object f;

    public fd3(ld3 ld3Var, int i, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.d = ld3Var;
        this.e = i;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        int i = this.e;
        ld3 ld3Var = this.d;
        switch (b) {
            case 0:
                fd3 fd3Var = new fd3(ld3Var, i, p13Var, (byte) 0);
                fd3Var.c = ((Boolean) obj).booleanValue();
                return fd3Var;
            default:
                fd3 fd3Var2 = new fd3(ld3Var, i, p13Var, (byte) 1);
                fd3Var2.c = ((Boolean) obj).booleanValue();
                return fd3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        p13 p13Var = (p13) obj2;
        switch (b) {
            case 0:
                return ((fd3) create(bool, p13Var)).invokeSuspend(rdeVar);
            default:
                return ((fd3) create(bool, p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
