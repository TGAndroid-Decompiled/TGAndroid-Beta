package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class c83 extends ey2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final jpf d;
    public int e;

    public c83(jpf jpfVar, ey2 ey2Var) {
        super(ey2Var);
        this.d = jpfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.Q(null, null, this);
    }
}
