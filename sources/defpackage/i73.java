package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class i73 extends lx2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final hof d;
    public int e;

    public i73(hof hofVar, lx2 lx2Var) {
        super(lx2Var);
        this.d = hofVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.O(null, null, this);
    }
}
