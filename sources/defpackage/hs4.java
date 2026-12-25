package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class hs4 extends w13 {
    public LinkedHashMap a;
    public Iterator b;
    public esa c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final is4 h;
    public int n;

    public hs4(is4 is4Var, v13 v13Var) {
        super(v13Var);
        this.h = is4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
