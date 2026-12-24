package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class bc3 extends y13 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final sye d;
    public int e;

    public bc3(sye syeVar, y13 y13Var) {
        super(y13Var);
        this.d = syeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.p(null, null, this);
    }
}
