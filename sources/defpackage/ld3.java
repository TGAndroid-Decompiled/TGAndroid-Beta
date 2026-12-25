package defpackage;
public final class ld3 extends bzb implements o15 {
    public final byte a;
    public byte b;
    public boolean c;
    public final rd3 d;
    public final int e;
    public Object f;

    public ld3(rd3 rd3Var, int i, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.d = rd3Var;
        this.e = i;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        int i = this.e;
        rd3 rd3Var = this.d;
        switch (b) {
            case 0:
                ld3 ld3Var = new ld3(rd3Var, i, v13Var, (byte) 0);
                ld3Var.c = ((Boolean) obj).booleanValue();
                return ld3Var;
            default:
                ld3 ld3Var2 = new ld3(rd3Var, i, v13Var, (byte) 1);
                ld3Var2.c = ((Boolean) obj).booleanValue();
                return ld3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        v13 v13Var = (v13) obj2;
        switch (b) {
            case 0:
                return ((ld3) create(bool, v13Var)).invokeSuspend(etcVar);
            default:
                return ((ld3) create(bool, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
