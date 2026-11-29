package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class a93 extends yib implements ws4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final w93 n;
    public final nba r;

    public a93(w93 w93Var, nba nbaVar, fy2 fy2Var) {
        super(1, fy2Var);
        this.n = w93Var;
        this.r = nbaVar;
    }

    @Override
    public final fy2 create(fy2 fy2Var) {
        return new a93(this.n, this.r, fy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((a93) create((fy2) obj)).invokeSuspend(icc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
