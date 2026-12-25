package defpackage;
public final class bs4 extends bzb implements o15 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public bs4(Object obj, Object obj2, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new bs4((cs4) this.c, (wsa) obj2, v13Var, (byte) 0);
            case 1:
                return new bs4((s1b) this.c, (kra) obj2, v13Var, (byte) 1);
            default:
                return new bs4((fld) obj2, v13Var);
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
                return ((bs4) create(q23Var, v13Var)).invokeSuspend(etcVar);
            case 1:
                return ((bs4) create(q23Var, v13Var)).invokeSuspend(etcVar);
            default:
                return ((bs4) create(q23Var, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public bs4(fld fldVar, v13 v13Var) {
        super(2, v13Var);
        this.a = (byte) 2;
        this.d = fldVar;
    }
}
