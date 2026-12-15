package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class na3 extends spb implements qv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final jb3 n;
    public final wha r;

    public na3(jb3 jb3Var, wha whaVar, qz2 qz2Var) {
        super(1, qz2Var);
        this.n = jb3Var;
        this.r = whaVar;
    }

    @Override
    public final qz2 create(qz2 qz2Var) {
        return new na3(this.n, this.r, qz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((na3) create((qz2) obj)).invokeSuspend(fjc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
