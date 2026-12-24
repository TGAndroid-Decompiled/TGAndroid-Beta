package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class m93 extends oz2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final eyf d;
    public int e;

    public m93(eyf eyfVar, oz2 oz2Var) {
        super(oz2Var);
        this.d = eyfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.R(null, null, this);
    }
}
