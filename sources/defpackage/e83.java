package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class e83 extends gy2 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final bnf d;
    public int e;

    public e83(bnf bnfVar, gy2 gy2Var) {
        super(gy2Var);
        this.d = bnfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.O(null, null, this);
    }
}
