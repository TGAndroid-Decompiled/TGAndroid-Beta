package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class e83 extends vjb implements ws4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final a93 n;
    public final nca r;

    public e83(a93 a93Var, nca ncaVar, kx2 kx2Var) {
        super(1, kx2Var);
        this.n = a93Var;
        this.r = ncaVar;
    }

    @Override
    public final kx2 create(kx2 kx2Var) {
        return new e83(this.n, this.r, kx2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((e83) create((kx2) obj)).invokeSuspend(edc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
