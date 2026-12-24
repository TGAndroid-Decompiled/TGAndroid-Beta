package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class ia3 extends lsb implements aw4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final eb3 n;
    public final yja r;

    public ia3(eb3 eb3Var, yja yjaVar, nz2 nz2Var) {
        super(1, nz2Var);
        this.n = eb3Var;
        this.r = yjaVar;
    }

    @Override
    public final nz2 create(nz2 nz2Var) {
        return new ia3(this.n, this.r, nz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ia3) create((nz2) obj)).invokeSuspend(emc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
