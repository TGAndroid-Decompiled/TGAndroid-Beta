package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class d93 extends ez2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final psf d;
    public int e;

    public d93(psf psfVar, ez2 ez2Var) {
        super(ez2Var);
        this.d = psfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.P(null, null, this);
    }
}
