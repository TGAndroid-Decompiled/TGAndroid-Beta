package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class ln4 extends rz2 {
    public LinkedHashMap a;
    public Iterator b;
    public rja c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final mn4 h;
    public int n;

    public ln4(mn4 mn4Var, qz2 qz2Var) {
        super(qz2Var);
        this.h = mn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
