package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class kn4 extends rz2 {
    public LinkedHashMap a;
    public Iterator b;
    public oja c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final ln4 h;
    public int n;

    public kn4(ln4 ln4Var, qz2 qz2Var) {
        super(qz2Var);
        this.h = ln4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
