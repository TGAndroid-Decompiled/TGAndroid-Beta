package defpackage;

import java.io.File;
public final class ha3 extends hob implements rv4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public ha3(Object obj, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ha3 ha3Var = new ha3((va3) obj2, dz2Var, (byte) 0);
                ha3Var.c = obj;
                return ha3Var;
            default:
                ha3 ha3Var2 = new ha3((File) obj2, dz2Var, (byte) 1);
                ha3Var2.c = obj;
                return ha3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                return ((ha3) create((vp4) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            default:
                return ((ha3) create((kw8) obj, (dz2) obj2)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
