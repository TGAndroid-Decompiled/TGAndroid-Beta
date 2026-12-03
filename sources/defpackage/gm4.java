package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class gm4 extends yy2 {
    public LinkedHashMap a;
    public Iterator b;
    public vfa c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final hm4 h;
    public int n;

    public gm4(hm4 hm4Var, xy2 xy2Var) {
        super(xy2Var);
        this.h = hm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
