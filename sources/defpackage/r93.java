package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class r93 extends ulb implements mu4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final na3 n;
    public final hea r;

    public r93(na3 na3Var, hea heaVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.n = na3Var;
        this.r = heaVar;
    }

    @Override
    public final wy2 create(wy2 wy2Var) {
        return new r93(this.n, this.r, wy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((r93) create((wy2) obj)).invokeSuspend(gfc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
