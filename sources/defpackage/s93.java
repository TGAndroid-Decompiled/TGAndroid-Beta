package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class s93 extends ulb implements nu4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final oa3 n;
    public final hea r;

    public s93(oa3 oa3Var, hea heaVar, xy2 xy2Var) {
        super(1, xy2Var);
        this.n = oa3Var;
        this.r = heaVar;
    }

    @Override
    public final xy2 create(xy2 xy2Var) {
        return new s93(this.n, this.r, xy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((s93) create((xy2) obj)).invokeSuspend(gfc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
