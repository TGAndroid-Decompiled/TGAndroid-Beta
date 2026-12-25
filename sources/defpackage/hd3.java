package defpackage;
public final class hd3 extends bzb implements o15 {
    public final byte a;
    public byte b;
    public final rd3 c;

    public hd3(rd3 rd3Var, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = rd3Var;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        rd3 rd3Var = this.c;
        switch (b) {
            case 0:
                return new hd3(rd3Var, v13Var, (byte) 0);
            default:
                return new hd3(rd3Var, v13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
            case 0:
                return ((hd3) create(q23Var, v13Var)).invokeSuspend(etcVar);
            default:
                return ((hd3) create(q23Var, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
