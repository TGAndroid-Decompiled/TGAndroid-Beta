package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
public final class dr4 extends w03 {
    public LinkedHashMap a;
    public Iterator b;
    public nra c;
    public LinkedHashMap d;
    public Object e;
    public Object f;
    public final er4 h;
    public int n;

    public dr4(er4 er4Var, v03 v03Var) {
        super(v03Var);
        this.h = er4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.b(this);
    }
}
