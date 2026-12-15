package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class in4 extends rz2 {
    public LinkedHashMap a;
    public Iterator b;
    public lja c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final jn4 h;
    public int n;

    public in4(jn4 jn4Var, qz2 qz2Var) {
        super(qz2Var);
        this.h = jn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
