package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class f93 extends hz2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final xsf d;
    public int e;

    public f93(xsf xsfVar, hz2 hz2Var) {
        super(hz2Var);
        this.d = xsfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.S(null, null, this);
    }
}
