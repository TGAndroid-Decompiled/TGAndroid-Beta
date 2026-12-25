package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class vc3 extends bzb implements a15 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final rd3 n;
    public final qqa r;

    public vc3(rd3 rd3Var, qqa qqaVar, v13 v13Var) {
        super(1, v13Var);
        this.n = rd3Var;
        this.r = qqaVar;
    }

    @Override
    public final v13 create(v13 v13Var) {
        return new vc3(this.n, this.r, v13Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((vc3) create((v13) obj)).invokeSuspend(etc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
