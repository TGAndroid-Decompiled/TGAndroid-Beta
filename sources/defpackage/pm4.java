package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class pm4 extends xy2 {
    public LinkedHashMap a;
    public Iterator b;
    public cha c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final qm4 h;
    public int n;

    public pm4(qm4 qm4Var, wy2 wy2Var) {
        super(wy2Var);
        this.h = qm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
