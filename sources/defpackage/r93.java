package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class r93 extends rz2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final iuf d;
    public int e;

    public r93(iuf iufVar, rz2 rz2Var) {
        super(rz2Var);
        this.d = iufVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.P(null, null, this);
    }
}
