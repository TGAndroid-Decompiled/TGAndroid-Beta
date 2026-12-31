package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class i73 extends ix2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final rfi d;
    public int e;

    public i73(rfi rfiVar, ix2 ix2Var) {
        super(ix2Var);
        this.d = rfiVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, null, this);
    }
}
