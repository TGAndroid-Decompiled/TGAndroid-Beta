package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class v83 extends xy2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final yrf d;
    public int e;

    public v83(yrf yrfVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = yrfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.Q(null, null, this);
    }
}
