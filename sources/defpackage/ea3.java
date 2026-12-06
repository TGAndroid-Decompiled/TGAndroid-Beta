package defpackage;

import java.io.File;
public final class ea3 extends pnb implements ov4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public ea3(Object obj, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ea3 ea3Var = new ea3((sa3) obj2, bz2Var, (byte) 0);
                ea3Var.c = obj;
                return ea3Var;
            default:
                ea3 ea3Var2 = new ea3((File) obj2, bz2Var, (byte) 1);
                ea3Var2.c = obj;
                return ea3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                return ((ea3) create((rp4) obj, (bz2) obj2)).invokeSuspend(chcVar);
            default:
                return ((ea3) create((ov8) obj, (bz2) obj2)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
