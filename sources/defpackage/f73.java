package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class f73 extends jx2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final pmf d;
    public int e;

    public f73(pmf pmfVar, jx2 jx2Var) {
        super(jx2Var);
        this.d = pmfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.O(null, null, this);
    }
}
