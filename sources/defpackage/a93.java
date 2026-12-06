package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class a93 extends cz2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final esf d;
    public int e;

    public a93(esf esfVar, cz2 cz2Var) {
        super(cz2Var);
        this.d = esfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.P(null, null, this);
    }
}
