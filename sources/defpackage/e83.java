package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class e83 extends ajb implements hu4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final a93 n;
    public final r7g r;

    public e83(a93 a93Var, r7g r7gVar, hx2 hx2Var) {
        super(1, hx2Var);
        this.n = a93Var;
        this.r = r7gVar;
    }

    @Override
    public final hx2 create(hx2 hx2Var) {
        return new e83(this.n, this.r, hx2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((e83) create((hx2) obj)).invokeSuspend(fgf.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
