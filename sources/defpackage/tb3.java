package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class tb3 extends q13 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final yhg d;
    public int e;

    public tb3(yhg yhgVar, q13 q13Var) {
        super(q13Var);
        this.d = yhgVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.m(null, null, this);
    }
}
